package com.nit.Testpackage;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nit.controller.UserController;
import com.nit.dto.UserRegisterDto;
import com.nit.entity.UserRegister;
import com.nit.service.IuserService;

@WebMvcTest(UserController.class)
public class UserRegisterControllerTest {
	
	@Autowired
	private MockMvc mockmvc;
	
	@MockBean
	private IuserService service;
	
	@Test
	public void testUserRegistration() throws Exception {
		
		UserRegisterDto userrequest= new UserRegisterDto();
		userrequest.setEmail("xyz@gmail.com");
		userrequest.setPassword("gyana@123");
		
		// mockmvc response
		UserRegister mockresponse= new UserRegister();
		mockresponse.setId(1);
		mockresponse.setEmail("xyz@gmail.com");
		
		when(service.InsertUser(userrequest)).thenReturn(mockresponse);
		
		mockmvc.perform(post("/register")
			.contentType(MediaType.APPLICATION_JSON)
			.accept(MediaType.APPLICATION_JSON)
			.content(new ObjectMapper().writeValueAsString(mockresponse))
			)
			.andExpect(status().isCreated())
			.andExpect(content().contentType(MediaType.APPLICATION_JSON));
		
	}
	
	

}
