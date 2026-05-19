package com.finflow.service;

import com.finflow.dto.goal.AporteMetaDto;
import com.finflow.dto.goal.MetaAhorroDto;
import com.finflow.model.SavingsGoal;
import com.finflow.model.User;

import java.util.List;

public interface SavingsGoalService {
    SavingsGoal crear(MetaAhorroDto dto, User usuario);
    SavingsGoal registrarAporte(AporteMetaDto dto, User usuario);
    SavingsGoal editar(Long id, MetaAhorroDto dto, User usuario);
    void eliminar(Long id, User usuario);
    List<SavingsGoal> listarPorUsuario(User usuario);
}
