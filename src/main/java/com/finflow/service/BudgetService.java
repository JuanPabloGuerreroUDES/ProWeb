package com.finflow.service;

import com.finflow.dto.budget.PresupuestoDto;
import com.finflow.model.Account;
import com.finflow.model.Budget;
import com.finflow.model.Category;
import com.finflow.model.User;

import java.time.LocalDate;
import java.util.List;

public interface BudgetService {
    Budget crear(PresupuestoDto dto, User usuario);
    Budget actualizar(Long id, PresupuestoDto dto, User usuario);
    void eliminar(Long id, Long cuentaId, User usuario);
    List<Budget> listarActivos(Long cuentaId, User usuario);
    double calcularPorcentajeUso(Budget budget);
    boolean verificarSiSuperaPresupuesto(Account account, Category category,
                                         LocalDate fecha, double montoNuevoGasto);
}
