package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BibliotecaTest {
    private static final int ID_INEXISTENTE = -1;
    private static final double TOLERANCIA = 0.001;

    private Biblioteca biblioteca;
    private Livro livro;
    private Aluno aluno;

    @BeforeEach
    void criarBiblioteca() {
        biblioteca = new Biblioteca();
        livro = biblioteca.cadastrarLivro("Titulo de teste", "Autora de teste");
        aluno = new Aluno("Aluno de teste");
        biblioteca.adicionarUsuario(aluno);
    }

    @Test
    void emprestarLivroDisponivel() {
        String resultado = biblioteca.emprestar(aluno.getId(), livro.getId());

        assertEquals("Emprestimo realizado.", resultado);
    }

    @Test
    void emprestarUsuarioInexistente() {
        String resultado = biblioteca.emprestar(ID_INEXISTENTE, livro.getId());

        assertEquals("Usuario nao encontrado.", resultado);
    }

    @Test
    void emprestarLivroInexistente() {
        String resultado = biblioteca.emprestar(aluno.getId(), ID_INEXISTENTE);

        assertEquals("Livro nao encontrado.", resultado);
    }

    @Test
    void emprestarLivroJaEmprestado() {
        biblioteca.emprestar(aluno.getId(), livro.getId());

        String resultado = biblioteca.emprestar(aluno.getId(), livro.getId());

        assertEquals("Livro indisponivel.", resultado);
    }

    @Test
    void emprestarLimiteAtingido() {
        Comunidade comunidade = new Comunidade("Comunidade de teste");
        biblioteca.adicionarUsuario(comunidade);
        Livro livro2 = biblioteca.cadastrarLivro("Titulo 2", "Autora 2");

        biblioteca.emprestar(comunidade.getId(), livro.getId());
        String resultado = biblioteca.emprestar(comunidade.getId(), livro2.getId());

        assertEquals("Limite de emprestimos atingido para o tipo comunidade.", resultado);
    }

    @Test
    void devolverComDoisDiasDeAtraso() {
        biblioteca.emprestar(aluno.getId(), livro.getId());

        String resultado = biblioteca.devolver(aluno.getId(), livro.getId(), 2);

        assertEquals("Devolucao realizada. Multa: R$ 2.0", resultado);
        assertTrue(livro.isDisponivel());
        assertEquals(2.0, biblioteca.getTotalMultasArrecadadas(), TOLERANCIA);
    }

    @Test
    void devolverUsuarioInexistente() {
        String resultado = biblioteca.devolver(ID_INEXISTENTE, livro.getId(), 0);

        assertEquals("Usuario nao encontrado.", resultado);
    }

    @Test
    void devolverLivroNaoEmprestado() {
        String resultado = biblioteca.devolver(aluno.getId(), livro.getId(), 0);

        assertEquals("Emprestimo nao encontrado.", resultado);
    }
    @Test
    void getLivrosDevolveListaNaoAlteravel() {
        Livro livroNovo = new Livro("Outro titulo", "Outra autora");

        org.junit.jupiter.api.Assertions.assertThrows(UnsupportedOperationException.class, () -> biblioteca.getLivros().add(livroNovo));
    }
    @Test
    void contarEmprestimosIgnoraEmprestimoDeOutroUsuario() {
        Aluno outroAluno = new Aluno("Outro aluno");
        biblioteca.adicionarUsuario(outroAluno);
        Livro outroLivro = biblioteca.cadastrarLivro("Outro titulo", "Outra autora");

        biblioteca.emprestar(aluno.getId(), livro.getId());

        String resultado = biblioteca.emprestar(outroAluno.getId(), outroLivro.getId());

        assertEquals("Emprestimo realizado.", resultado);
    }
    @Test
    void buscarEmprestimoNaoEncontraOutroLivro() {
        biblioteca.emprestar(aluno.getId(), livro.getId());
        Livro outroLivro = biblioteca.cadastrarLivro("Outro titulo", "Outra autora");

        String resultado = biblioteca.devolver(aluno.getId(), outroLivro.getId(), 0);

        assertEquals("Emprestimo nao encontrado.", resultado);
    }

    @Test
    void existeUsuarioEGetUsuarios() {
        assertTrue(biblioteca.existeUsuario(aluno.getId()));
        assertTrue(!biblioteca.existeUsuario(ID_INEXISTENTE));
        assertEquals(1, biblioteca.getUsuarios().size());
    }
}







