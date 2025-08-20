package com.todos.tests;

import java.io.IOException;

import org.testng.annotations.Test;

import com.todos.pages.TodosPage;
import com.todos.utils.Setup;

public class TodoTests extends Setup {

	public TodoTests() throws IOException {
		super();
		
	}
	
	TodosPage todoPage;
	
	@Test
	public void addTodo() throws IOException {
		todoPage = new TodosPage();
		todoPage.submitTodo(prop.getProperty("todo1"));
	}
	
	

}
