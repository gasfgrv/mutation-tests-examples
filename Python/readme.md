# Mutmut

- Instalação: `pip install mutmut`
- Crie um arquivo chamado setup.cfg na raiz (para o mutmut saber onde estão os testes):
  - ```editorconfig
    [mutmut]
    paths_to_mutate=bhaskara.py
    tests_dir=.
    ```
- Rodar os testes mutantes: `mutmut run`
- Ver resultados: `mutmut results`
- Mostrar a diferença exata entre o código original e o mutante: `mutmut show <módulo>.<identificador interno de um mutante específico>
`