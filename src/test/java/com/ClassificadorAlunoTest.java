package com;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ClassificadorAlunoTest {

    @Test
    void deveRetornarAprovado() {
        ClassificadorAluno service = new ClassificadorAluno();
        assertEquals("Aprovado", service.classificar(8.0, 90.0));
    }

    @Test
    void deveRetornarRecuperacao() {
        ClassificadorAluno service = new ClassificadorAluno();
        assertEquals("Recuperação", service.classificar(6.0, 80.0));
    }

    @Test
    void deveRetornarReprovadoPorNota() {
        ClassificadorAluno service = new ClassificadorAluno();
        assertEquals("Reprovado por nota", service.classificar(3.0, 85.0));
    }

    @Test
    void deveRetornarReprovadoPorFrequencia() {
        ClassificadorAluno service = new ClassificadorAluno();
        assertEquals("Reprovado por frequência", service.classificar(9.0, 60.0));
    }
}