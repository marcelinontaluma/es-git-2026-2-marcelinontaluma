package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EmprestimoTest {
    private static final double TOLERANCIA = 0.001;

    @Test
    void alunoPagaUmRealPorDia() {
        Emprestimo emprestimo = new Emprestimo(new Aluno("Aluno"), new Livro("Titulo", "Autora"));

        assertEquals(5.0, emprestimo.calcularMulta(5), TOLERANCIA);
    }

    @Test
    void alunoZeroDiasSemMulta() {
        Emprestimo emprestimo = new Emprestimo(new Aluno("Aluno"), new Livro("Titulo", "Autora"));

        assertEquals(0.0, emprestimo.calcularMulta(0), TOLERANCIA);
    }

    @Test
    void alunoUmDiaUmReal() {
        Emprestimo emprestimo = new Emprestimo(new Aluno("Aluno"), new Livro("Titulo", "Autora"));

        assertEquals(1.0, emprestimo.calcularMulta(1), TOLERANCIA);
    }

    @Test
    void alunoDiasNegativosMultaNegativa() {
        // Descreve o comportamento atual: atraso negativo produz multa negativa.
        // Deve mudar se a regra for corrigida.
        Emprestimo emprestimo = new Emprestimo(new Aluno("Aluno"), new Livro("Titulo", "Autora"));

        assertEquals(-1.0, emprestimo.calcularMulta(-1), TOLERANCIA);
    }

    @Test
    void professorPagaMeioRealPorDia() {
        Emprestimo emprestimo = new Emprestimo(new Professor("Professor"), new Livro("Titulo", "Autora"));

        assertEquals(2.5, emprestimo.calcularMulta(5), TOLERANCIA);
    }

    @Test
    void comunidadePagaDoisReaisPorDia() {
        Emprestimo emprestimo = new Emprestimo(new Comunidade("Comunidade"), new Livro("Titulo", "Autora"));

        assertEquals(10.0, emprestimo.calcularMulta(5), TOLERANCIA);
    }

    @Test
    void servidorPagaSetentaECincoCentavosPorDia() {
        Emprestimo emprestimo = new Emprestimo(new Servidor("Servidor"), new Livro("Titulo", "Autora"));

        assertEquals(3.0, emprestimo.calcularMulta(4), TOLERANCIA);
    }

    @Test
    void encerrarDevolveLivroEDaMulta() {
        Livro livro = new Livro("Titulo", "Autora");
        Emprestimo emprestimo = new Emprestimo(new Aluno("Aluno"), livro);

        double multa = emprestimo.encerrar(2);

        assertTrue(livro.isDisponivel());
        assertEquals(2.0, multa, TOLERANCIA);
    }
}
