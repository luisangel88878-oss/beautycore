package com.sena.beautycore.serviceImplement.pedidos;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.beautycore.dtos.pedidos.PedidoDto;
import com.sena.beautycore.dtos.pedidos.PedidoDtoResponse;
import com.sena.beautycore.mappers.pedidos.PedidoMapper;
import com.sena.beautycore.models.Cliente;
import com.sena.beautycore.models.Domiciliario;
import com.sena.beautycore.models.pedidos.EstadoPedido;
import com.sena.beautycore.models.pedidos.MetodoPago;
import com.sena.beautycore.models.pedidos.Pedido;
import com.sena.beautycore.repositoryes.ClienteRepository;
import com.sena.beautycore.repositoryes.DomiciliarioRepository;
import com.sena.beautycore.repositoryes.EstadoPedidoRepository;
import com.sena.beautycore.repositoryes.MetodoPagoRepository;
import com.sena.beautycore.repositoryes.PedidoRepository;
import com.sena.beautycore.service.pedidos.PedidoService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
@Service 
@RequiredArgsConstructor 

public class PedidoServiceImplement implements PedidoService {

    private final PedidoRepository pedidoRepo;
    private final ClienteRepository clienteRepository;
    private final DomiciliarioRepository domiciliarioRepository;
    private final EstadoPedidoRepository estadoPedidoRepo;
    private final MetodoPagoRepository metodoPagoRepo;
    private final PedidoMapper pedidoMapper;

    @Override
    @Transactional
    public PedidoDtoResponse crearPedido(PedidoDto dto) {
        // 1. Validamos que existan las llaves foraneas obligatorias
        Cliente cliente = clienteRepository.findById(dto.getIdCliente())
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado con ID: " + dto.getIdCliente()));

        EstadoPedido estado = estadoPedidoRepo.findById(dto.getIdEstadoPedido())
                .orElseThrow(
                        () -> new EntityNotFoundException("Estado no encontrado con ID: " + dto.getIdEstadoPedido()));

        MetodoPago metodoPago = metodoPagoRepo.findById(dto.getIdMetodoPago())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Metodo de pago no encontrado con ID: " + dto.getIdMetodoPago()));

        // 2. Convertimos DTO a Entidad y asignamos relaciones con set tradicionales
        Pedido pedido = pedidoMapper.toEntidad(dto);
        pedido.setCliente(cliente);
        pedido.setEstadoPedido(estado);
        pedido.setMetodoPago(metodoPago);

        // 3. Si enviaron domiciliario, lo buscamos y asignamos
        if (dto.getIdDomiciliario() != null) {
            Domiciliario domiciliario = domiciliarioRepository.findById(dto.getIdDomiciliario())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Domiciliario no encontrado con ID: " + dto.getIdDomiciliario()));
            pedido.setDomiciliario(domiciliario);
        }

        // 4. Si no enviaron fecha, pone la fecha de hoy automaticamente
        if (dto.getFechaPedido() == null) {
            pedido.setFechaPedido(LocalDate.now());
        }

        return pedidoMapper.toResponseDto(pedidoRepo.save(pedido));
    }

    // readOnly = true: Optimiza la consulta avisando que solo vamos a leer datos,
    // no a modificar.
    @Override
    @Transactional(readOnly = true)
    public List<PedidoDtoResponse> listarPedidos() {
        return pedidoRepo.findAll()
                .stream()
                .map(pedidoMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PedidoDtoResponse obtenerPorId(Integer id) {
        Pedido pedido = pedidoRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Pedido no encontrado con ID: " + id));
        return pedidoMapper.toResponseDto(pedido);
    }

    @Override
    @Transactional
    public PedidoDtoResponse actualizarPedido(Integer id, PedidoDto dto) {
        Pedido pedido = pedidoRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Pedido no encontrado con ID: " + id));

        Cliente cliente = clienteRepository.findById(dto.getIdCliente())
                .orElseThrow(() -> new EntityNotFoundException("Cliente no encontrado con ID: " + dto.getIdCliente()));

        EstadoPedido estado = estadoPedidoRepo.findById(dto.getIdEstadoPedido())
                .orElseThrow(
                        () -> new EntityNotFoundException("Estado no encontrado con ID: " + dto.getIdEstadoPedido()));

        MetodoPago metodoPago = metodoPagoRepo.findById(dto.getIdMetodoPago())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Metodo de pago no encontrado con ID: " + dto.getIdMetodoPago()));

        pedido.setCliente(cliente);
        pedido.setEstadoPedido(estado);
        pedido.setMetodoPago(metodoPago);

        if (dto.getIdDomiciliario() != null) {
            Domiciliario domiciliario = domiciliarioRepository.findById(dto.getIdDomiciliario())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Domiciliario no encontrado con ID: " + dto.getIdDomiciliario()));
            pedido.setDomiciliario(domiciliario);
        } else {
            pedido.setDomiciliario(null);
        }

        if (dto.getNumeroPedido() != null && !dto.getNumeroPedido().isBlank()) {
            pedido.setNumeroPedido(dto.getNumeroPedido());
        }
        if (dto.getFechaPedido() != null) {
            pedido.setFechaPedido(dto.getFechaPedido());
        }

        return pedidoMapper.toResponseDto(pedidoRepo.save(pedido));
    }

    @Override
    @Transactional
    public void eliminarPedido(Integer id) {
        if (!pedidoRepo.existsById(id)) {
            throw new EntityNotFoundException("Pedido no encontrado con ID: " + id);
        }
        pedidoRepo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public PedidoDtoResponse buscarPorNumeroPedido(String numeroPedido) {
        Pedido pedido = pedidoRepo.findByNumeroPedido(numeroPedido)
                .orElseThrow(() -> new EntityNotFoundException("No existe un pedido con el numero: " + numeroPedido));
        return pedidoMapper.toResponseDto(pedido);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PedidoDtoResponse> listarPorCliente(Long idCliente) {
        return pedidoRepo.findByClienteId(idCliente)
                .stream()
                .map(pedidoMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PedidoDtoResponse> listarPorDomiciliario(Long idDomiciliario) {
        return pedidoRepo.findByDomiciliarioId(idDomiciliario)
                .stream()
                .map(pedidoMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PedidoDtoResponse> listarPorEstado(Byte idEstadoPedido) {
        return pedidoRepo.findByEstadoPedidoIdEstadoPedido(idEstadoPedido)
                .stream()
                .map(pedidoMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<PedidoDtoResponse> listarPorFecha(LocalDate fecha) {
        return pedidoRepo.findByFechaPedido(fecha)
                .stream()
                .map(pedidoMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional
    public PedidoDtoResponse asignarDomiciliario(Integer idPedido, Long idDomiciliario) {
        Pedido pedido = pedidoRepo.findById(idPedido)
                .orElseThrow(() -> new EntityNotFoundException("Pedido no encontrado con ID: " + idPedido));

        Domiciliario domiciliario = domiciliarioRepository.findById(idDomiciliario)
                .orElseThrow(() -> new EntityNotFoundException("Domiciliario no encontrado con ID: " + idDomiciliario));

        pedido.setDomiciliario(domiciliario);
        return pedidoMapper.toResponseDto(pedidoRepo.save(pedido));
    }

    @Override
    @Transactional
    public PedidoDtoResponse cambiarEstado(Integer idPedido, Byte idEstadoPedido) {
        Pedido pedido = pedidoRepo.findById(idPedido)
                .orElseThrow(() -> new EntityNotFoundException("Pedido no encontrado con ID: " + idPedido));

        EstadoPedido estado = estadoPedidoRepo.findById(idEstadoPedido)
                .orElseThrow(() -> new EntityNotFoundException("Estado no encontrado con ID: " + idEstadoPedido));

        pedido.setEstadoPedido(estado);
        return pedidoMapper.toResponseDto(pedidoRepo.save(pedido));
    }

}
