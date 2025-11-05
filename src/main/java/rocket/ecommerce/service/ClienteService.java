package rocket.ecommerce.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rocket.ecommerce.dto.ClienteDTO;
import rocket.ecommerce.exception.ResourceNotFoundException;
import rocket.ecommerce.model.Cliente;
import rocket.ecommerce.repository.ClienteRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Transactional(readOnly = true)
    public List<ClienteDTO> findAll() {
        return clienteRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ClienteDTO findById(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado com ID: " + id));
        return toDTO(cliente);
    }

    @Transactional
    public ClienteDTO create(ClienteDTO dto) {
        if (clienteRepository.existsByDocumento(dto.getDocumento())) {
            throw new IllegalArgumentException("Documento já cadastrado");
        }
        if (clienteRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Email já cadastrado");
        }

        Cliente cliente = toEntity(dto);
        Cliente saved = clienteRepository.save(cliente);
        return toDTO(saved);
    }

    @Transactional
    public ClienteDTO update(Long id, ClienteDTO dto) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado com ID: " + id));

        if (!cliente.getDocumento().equals(dto.getDocumento())
                && clienteRepository.existsByDocumento(dto.getDocumento())) {
            throw new IllegalArgumentException("Documento já cadastrado para outro cliente");
        }

        if (!cliente.getEmail().equals(dto.getEmail())
                && clienteRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Email já cadastrado para outro cliente");
        }

        cliente.setNome(dto.getNome());
        cliente.setDocumento(dto.getDocumento());
        cliente.setEmail(dto.getEmail());
        cliente.setTelefone(dto.getTelefone());
        cliente.setEndereco(dto.getEndereco());

        Cliente updated = clienteRepository.save(cliente);
        return toDTO(updated);
    }

    @Transactional
    public ClienteDTO partialUpdate(Long id, ClienteDTO dto) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado com ID: " + id));

        if (dto.getNome() != null) {
            cliente.setNome(dto.getNome());
        }
        if (dto.getDocumento() != null) {
            if (!cliente.getDocumento().equals(dto.getDocumento())
                    && clienteRepository.existsByDocumento(dto.getDocumento())) {
                throw new IllegalArgumentException("Documento já cadastrado para outro cliente");
            }
            cliente.setDocumento(dto.getDocumento());
        }
        if (dto.getEmail() != null) {
            if (!cliente.getEmail().equals(dto.getEmail())
                    && clienteRepository.existsByEmail(dto.getEmail())) {
                throw new IllegalArgumentException("Email já cadastrado para outro cliente");
            }
            cliente.setEmail(dto.getEmail());
        }
        if (dto.getTelefone() != null) {
            cliente.setTelefone(dto.getTelefone());
        }
        if (dto.getEndereco() != null) {
            cliente.setEndereco(dto.getEndereco());
        }

        Cliente updated = clienteRepository.save(cliente);
        return toDTO(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new ResourceNotFoundException("Cliente não encontrado com ID: " + id);
        }
        clienteRepository.deleteById(id);
    }

    private ClienteDTO toDTO(Cliente cliente) {
        return new ClienteDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getDocumento(),
                cliente.getEmail(),
                cliente.getTelefone(),
                cliente.getEndereco()
        );
    }

    private Cliente toEntity(ClienteDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setNome(dto.getNome());
        cliente.setDocumento(dto.getDocumento());
        cliente.setEmail(dto.getEmail());
        cliente.setTelefone(dto.getTelefone());
        cliente.setEndereco(dto.getEndereco());
        return cliente;
    }
}