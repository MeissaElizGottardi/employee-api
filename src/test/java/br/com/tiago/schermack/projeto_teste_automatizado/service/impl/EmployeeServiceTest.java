package br.com.tiago.schermack.projeto_teste_automatizado.service.impl;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.springframework.boot.test.context.SpringBootTest;

import br.com.tiago.schermack.projeto_teste_automatizado.dto.EmployeeRequestDTO;
import br.com.tiago.schermack.projeto_teste_automatizado.dto.EmployeeResponseDTO;
import br.com.tiago.schermack.projeto_teste_automatizado.entity.Employee;
import br.com.tiago.schermack.projeto_teste_automatizado.repository.EmployeeRepository;
import jakarta.persistence.EntityNotFoundException;



@SpringBootTest
class EmployeeServiceTest {

    @InjectMocks
    private EmployeeService employeeService;

    @Mock
    private EmployeeRepository employeeRepository;
 
    @Test
    public void DevCriarUmEmpregadoERetornarResponseDTO() {

        //arrange
        EmployeeRequestDTO requestDTO = new EmployeeRequestDTO("Tiago", "tiago@gmail.com");
        Employee employeeSaved = new Employee(requestDTO.firstName(), requestDTO.email());
        employeeSaved.setId(1L);

        when(employeeRepository.save(any(Employee.class))).thenReturn(employeeSaved);  

        //act
        EmployeeResponseDTO responseDTO = employeeService.create(requestDTO);

         //assert
        assertEquals(1L,responseDTO.id());
        assertEquals("Tiago",responseDTO.firstName());
        assertEquals("tiago@gmail.com",responseDTO.email());

        verify(employeeRepository, times(1)).save(any(Employee.class));
    }
    
        @Test
        public void DeveAtualizarAsInformaçõesComSucesso(){

        //atualização de funcionario

        //arrange
        EmployeeRequestDTO requestDTO = new EmployeeRequestDTO("Tiago", "tiago@gmail.com");
        Employee employeeSaved = new Employee("Matteo", "matteo@gmail.com");
        employeeSaved.setId(1L);

        when(employeeRepository.findById(1L))
        .thenReturn(Optional.of(employeeSaved)); 
        
        //Act
        EmployeeResponseDTO responseDTO = employeeService.update(1L,requestDTO);
        
         //assert
        assertEquals(1L,responseDTO.id());
        assertEquals("Tiago",responseDTO.firstName());
        assertEquals("tiago@gmail.com",responseDTO.email());
        }
        
    
        @Test
        public void NaoDeveAtualizarFuncionarioQueNaoExiste(){

        //arrange
        EmployeeRequestDTO requestDTO = new EmployeeRequestDTO("Tiago", "tiago@gmail.com");
        when(employeeRepository.findById(1L))
        .thenReturn(Optional.empty());

        //Act & assert
         assertThrows(EntityNotFoundException.class, () -> {
        employeeService.update(1L, requestDTO);
        });

        // Garantir que não salvou nada
        verify(employeeRepository, never()).save(any());
}

        @Test
        public void DeveExcluirFuncionarioExistente() {

        // Arrange
       Employee employee = new Employee("Tiago", "tiago@gmail.com");
        employee.setId(1L);

        when(employeeRepository.findById(1L))
            .thenReturn(Optional.of(employee));

        // Act
        employeeService.delete(1L);

        // Assert
        verify(employeeRepository).delete(employee);
}



        }
        






        


      


