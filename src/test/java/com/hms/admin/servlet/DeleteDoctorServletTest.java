package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DeleteDoctorServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private HttpSession session;

    @Mock
    private DoctorDAO doctorDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private DeleteDoctorServlet deleteDoctorServlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("id")).thenReturn("1");
        when(request.getSession()).thenReturn(session);
        when(DBConnection.getConn()).thenReturn(dbConnection);
    }

    @Test
    public void testDoGetValidId() throws ServletException, IOException {
        when(doctorDAO.deleteDoctorById(anyInt())).thenReturn(true);
        deleteDoctorServlet.doGet(request, response);
        assertEquals("Doctor Deleted Successfully.", session.getAttribute("successMsg"));
        assertEquals("admin/view_doctor.jsp", response.getHeader("Location"));
    }

    @Test
    public void testDoGetInvalidId() throws ServletException, IOException {
        when(doctorDAO.deleteDoctorById(anyInt())).thenReturn(false);
        deleteDoctorServlet.doGet(request, response);
        assertEquals("Something went wrong on server!", session.getAttribute("errorMsg"));
        assertEquals("admin/view_doctor.jsp", response.getHeader("Location"));
    }

    @Test
    public void testDoGetNullId() {
        when(request.getParameter("id")).thenReturn(null);
        assertThrows(NumberFormatException.class, () -> deleteDoctorServlet.doGet(request, response));
    }

    @Test
    public void testDoGetEmptyId() {
        when(request.getParameter("id")).thenReturn("");
        assertThrows(NumberFormatException.class, () -> deleteDoctorServlet.doGet(request, response));
    }

    @Test
    public void testDoGetNonIntegerId() {
        when(request.getParameter("id")).thenReturn("abc");
        assertThrows(NumberFormatException.class, () -> deleteDoctorServlet.doGet(request, response));
    }
}