package com.lcwd.test.serviceMockito;

import com.lcwd.test.repository.UserRepository;
import com.lcwd.test.services.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class) //Enables Mockito annotations in Junit 5
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void testGetUserGreeting_UserFound(){
        //Arrange (setup mock behaviour)
        when(userRepository.findUsernameById(1)).thenReturn("Mustakim");

        //Act (call the method test)
        String result = userService.getUserGreeting(1);

        //Assert (Verify result)
        Assertions.assertEquals("Hello, Mustakim!", result);
        System.out.println("testGetUserGreeting_UserFound");
    }

    @Test
    void testGetUserGreeting_UserNotFound(){
        when(userRepository.findUsernameById(99)).thenReturn(null);

        String result = userService.getUserGreeting(99);

        Assertions.assertEquals("User not found",result);
    }

}
