package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.Specialist;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SpecialistDAOTest {

    @Mock
    private Connection conn;

    @Mock
    private PreparedStatement pstmt;

    @Mock
    private ResultSet resultSet;

    @InjectMocks
    private SpecialistDAO specialistDAO;

    @BeforeEach
    public void setup() throws SQLException {
        when(conn.prepareStatement(any(String.class))).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(resultSet);
        when(resultSet.next()).thenReturn(true).thenReturn(false);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getString(2)).thenReturn("Specialist");
    }

    @Test
    public void testAddSpecialist() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        boolean result = specialistDAO.addSpecialist("Specialist");
        assertEquals(true, result);
        verify(pstmt, times(1)).setString(1, "Specialist");
        verify(pstmt, times(1)).executeUpdate();
    }

    @Test
    public void testAddSpecialistNullInput() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        assertThrows(SQLException.class, () -> specialistDAO.addSpecialist(null));
    }

    @Test
    public void testAddSpecialistEmptyInput() {
        SpecialistDAO specialistDAO = new SpecialistDAO(conn);
        assertThrows(SQLException.class, () -> specialistDAO.addSpecialist(""));
    }

    @Test
    public void testGetAllSpecialist() {
        List<Specialist> result = specialistDAO.getAllSpecialist();
        assertEquals(1, result.size());
        Specialist specialist = result.get(0);
        assertEquals(1, specialist.getId());
        assertEquals("Specialist", specialist.getSpecialistName());
    }

    @Test
    public void testGetAllSpecialistEmptyResult() {
        when(resultSet.next()).thenReturn(false);
        List<Specialist> result = specialistDAO.getAllSpecialist();
        assertEquals(0, result.size());
    }

    @Test
    public void testGetAllSpecialistException() {
        when(resultSet.next()).thenThrow(SQLException.class);
        assertThrows(SQLException.class, () -> specialistDAO.getAllSpecialist());
    }
}