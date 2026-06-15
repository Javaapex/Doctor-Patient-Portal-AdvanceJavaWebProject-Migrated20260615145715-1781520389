package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.stubbing.OngoingStubbing;

import jakarta.servlet.ServletException;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AdminLoginServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private AdminLoginServlet adminLoginServlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("email")).thenReturn("admin@gmail.com");
        when(request.getParameter("password")).thenReturn("admin");
    }

    @Test
    public void testAdminLoginSuccess() throws ServletException, IOException {
        // Arrange
        when(request.getSession()).thenReturn(mock(HttpSession.class));
        when(response.sendRedirect(anyString())).thenReturn(null);

        // Act
        adminLoginServlet.doPost(request, response);

        // Assert
        verify(response).sendRedirect("admin/index.jsp");
        verify(request.getSession()).setAttribute("adminObj", new User());
    }

    @Test
    public void testAdminLoginFailure() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("email")).thenReturn("wrong@gmail.com");
        when(request.getSession()).thenReturn(mock(HttpSession.class));
        when(response.sendRedirect(anyString())).thenReturn(null);

        // Act
        adminLoginServlet.doPost(request, response);

        // Assert
        verify(response).sendRedirect("admin_login.jsp");
        verify(request.getSession()).setAttribute("errorMsg", "Invalid Username or Password.");
    }

    @Test
    public void testAdminLoginNullEmail() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("email")).thenReturn(null);
        when(request.getSession()).thenReturn(mock(HttpSession.class));
        when(response.sendRedirect(anyString())).thenReturn(null);

        // Act and Assert
        assertThrows(ServletException.class, () -> adminLoginServlet.doPost(request, response));
    }

    @Test
    public void testAdminLoginEmptyPassword() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("email")).thenReturn("admin@gmail.com");
        when(request.getParameter("password")).thenReturn("");
        when(request.getSession()).thenReturn(mock(HttpSession.class));
        when(response.sendRedirect(anyString())).thenReturn(null);

        // Act and Assert
        assertThrows(ServletException.class, () -> adminLoginServlet.doPost(request, response));
    }

    @Test
    public void testAdminLoginException() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("email")).thenReturn("admin@gmail.com");
        when(request.getParameter("password")).thenReturn("admin");
        doThrow(new ServletException()).when(request.getSession()).setAttribute(anyString(), any(Object.class));

        // Act and Assert
        assertThrows(ServletException.class, () -> adminLoginServlet.doPost(request, response));
    }
}