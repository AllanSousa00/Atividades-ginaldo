# Atividade JavaFX - Mini Calculadora

Projeto criado seguindo o material do PowerPoint sobre JavaFX:

- `App.java`: ponto de entrada da aplicacao.
- `calc-view.fxml`: tela declarativa com `VBox`, `HBox`, `TextField`, `Button` e `Label`.
- `CalcController.java`: logica dos botoes e tratamento dos eventos.
- `styles.css`: estilo visual separado, como aparece na aula.

## Como executar

Se o Maven estiver instalado:

```bash
mvn javafx:run
```

Tambem da para abrir a pasta em uma IDE, como IntelliJ ou Eclipse, importar como projeto Maven e executar a classe `App`.

Obs.: JavaFX nao vem dentro do JDK em versoes atuais do Java. Por isso o projeto usa dependencias `org.openjfx` no `pom.xml`.
