package br.com.tiago.schermack.projeto_teste_automatizado.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import br.com.tiago.schermack.projeto_teste_automatizado.dto.EmployeeRequestDTO;
import br.com.tiago.schermack.projeto_teste_automatizado.dto.EmployeeResponseDTO;
import br.com.tiago.schermack.projeto_teste_automatizado.repository.EmployeeRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@SpringBootTest
@Transactional
public class EmployeeServiceIntegrationTest {


    @Autowired
    private EmployeeService  employeeService;

    @Autowired
    private EmployeeRepository employeeRepository;


    @Test
    void DeveCriarFuncionarioComSucesso(){

        //arrange
        EmployeeRequestDTO dto = new EmployeeRequestDTO("Meissa", "meissa.eliz@gmail.com");
        
        //act
        EmployeeResponseDTO response = employeeService.create(dto);

        //assert
        assertEquals(1L,response.id());
        assertEquals("Meissa",response.firstName());
        assertEquals("meissa.eliz@gmail.com",response.email());

    }

    @Test
    void DeveAtualizarFuncionarioComSucesso(){
    
    //arrange
     EmployeeRequestDTO create = new EmployeeRequestDTO("Meissa", "meissa@gmail.com");
     EmployeeRequestDTO uptade = new EmployeeRequestDTO("Gustavo", "gustavo@gmail.com");
     
    EmployeeResponseDTO responseCreate = employeeService.create(create);

    // act
    EmployeeResponseDTO response = employeeService.update(responseCreate.id(), uptade);

    //assert
        assertEquals(1L,response.id());
        assertEquals("Gustavo",response.firstName());
        assertEquals("gustavo@gmail.com",response.email());
    }

    @Test
    void NaoDeveAtualizarFuncionarioQueNaoExiste(){
    
    // arrange
    EmployeeRequestDTO dto = new EmployeeRequestDTO("Meissa", "meissa@gmail.com");

    // act + assert
    assertThrows(EntityNotFoundException.class, () -> {
        employeeService.update(99L, dto);
    });
    }

    @Test
    void DeveExcluirFuncionarioComSucesso(){

    //arrange
    EmployeeRequestDTO create = new EmployeeRequestDTO("Meissa", "meissa@gmail.com");
    EmployeeResponseDTO responseCreate = employeeService.create(create);

    //act
    employeeService.delete(responseCreate.id());

    //asserts
     assertThrows(EntityNotFoundException.class, () -> {
        employeeService.findById(responseCreate.id());
    });

    }

    @Test
    void NaoDeveExcluirFuncionarioQueNaoExiste(){

    // arrange
    EmployeeRequestDTO dto = new EmployeeRequestDTO("Meissa", "meissa@gmail.com");

    // act + assert
    assertThrows(EntityNotFoundException.class, () -> {
        employeeService.delete(99L);
    });
}
}




    

