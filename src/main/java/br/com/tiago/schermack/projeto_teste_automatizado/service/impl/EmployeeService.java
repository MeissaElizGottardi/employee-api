package br.com.tiago.schermack.projeto_teste_automatizado.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.tiago.schermack.projeto_teste_automatizado.dto.EmployeeRequestDTO;
import br.com.tiago.schermack.projeto_teste_automatizado.dto.EmployeeResponseDTO;
import br.com.tiago.schermack.projeto_teste_automatizado.entity.Employee;
import br.com.tiago.schermack.projeto_teste_automatizado.repository.EmployeeRepository;
import br.com.tiago.schermack.projeto_teste_automatizado.service.spec.IEmployeeService;
import jakarta.persistence.EntityNotFoundException;

@Service
@Transactional
public class EmployeeService implements IEmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public EmployeeResponseDTO create(EmployeeRequestDTO dto) {

        // cria o funcionario
        Employee employee = new Employee(dto.firstName(), dto.email());

        //salva o funcionario
        Employee employeeSaved = employeeRepository.save(employee);

        //retorna o funcionario salvo
        return new EmployeeResponseDTO(employeeSaved.getId(), employeeSaved.getFirstName(), employeeSaved.getEmail());
    }


    @Override
    public EmployeeResponseDTO update(Long id, EmployeeRequestDTO dto) {

        //procura funcionario no repositorio pelo id
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);

        //atualiza o e-mail e primeiro novo (id permanece o mesmo pois é unico)
        employee.setFirstName(dto.firstName());
        employee.setEmail    (dto.email());

        // retorna novas informações
        return new EmployeeResponseDTO(employee.getId(), employee.getFirstName(), employee.getEmail()
        );
    }


    @Override
    public void delete(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);

        employeeRepository.delete(employee);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponseDTO findById(Long id) {

        Employee employee = employeeRepository
                .findById   (id)
                .orElseThrow(EntityNotFoundException::new);

        return new EmployeeResponseDTO(employee.getId(), employee.getFirstName(), employee.getEmail()
        );
    }


    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponseDTO> findAll() {
        return employeeRepository.findAll()
                .stream()
                .map(e -> new EmployeeResponseDTO(
                        e.getId       (),
                        e.getFirstName(),
                        e.getEmail    ()
                ))
                .toList();
    }

}
