# Capitulo 8 - Testes de unidade

## Cobertura antes

![Cobertura antes](cobertura-1.png)

## Cobertura depois

![Cobertura depois](cobertura-2.png)

## Passo 3 do Exercicio 5

Ao comentar os assertEquals do teste do limite de emprestimos, a cobertura de Biblioteca nao mudou. A cobertura mostra o que foi executado pelos testes, nao o que foi verificado por eles.



## Extensao

- Teste getLivrosDevolveListaNaoAlteravel: verifica que a lista devolvida por getLivros() nao pode ser alterada.
- Teste contarEmprestimosIgnoraEmprestimoDeOutroUsuario: cobre o ramo falso do if em contarEmprestimos, com um segundo usuario com emprestimo.
- Teste buscarEmprestimoNaoEncontraOutroLivro: cobre o retorno null em buscarEmprestimo.
- Teste existeUsuarioEGetUsuarios: cobre existeUsuario e getUsuarios.

### Resultado final

- 26 testes passando
- Classe Biblioteca: 100% de instrucoes, 100% de ramos e 100% de linhas
