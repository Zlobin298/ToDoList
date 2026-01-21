package com.Task1;

import com.Task1.model.Authorization;
import com.Task1.repository.ToDoListRepository;
import com.Task1.service.impl.ToDoListService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class Task1ApplicationTests {
    @Mock
    ToDoListRepository repository;

    @InjectMocks
    ToDoListService service;

	@Test
    @DisplayName("Метод должен сохранять переданные значения")
	void save() {
        String email = "ojjdf@gamail.com";
        String password = "jjfsn2";

        Mockito.when(repository.save(any(Authorization.class))).thenAnswer(invocation -> invocation.getArgument(0));
        service.saveUser(new Authorization(email, password));
        Mockito.verify(repository, Mockito.times(1)).save(any(Authorization.class));
    }

    @Test
    @DisplayName("Метод должен проверять что в пароле элементов не меньше 5")
    void saveLengthNotNegativeFife() {
        String email = "ojjdf@gamail.com";
        String password = "n2";

        assertThrows(IllegalArgumentException.class, () ->
                service.saveUser(new Authorization(email, password))
        );

        Mockito.verify(repository, Mockito.never()).save(any(Authorization.class));
    }

}
