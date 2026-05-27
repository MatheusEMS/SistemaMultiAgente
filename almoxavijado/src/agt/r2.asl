
!start.


+!start : true <- .print("Guardo peças médias").

+peca(Tamanho) : Tamanho = med
    <- .print("percebi uma peca ", Tamanho, " e vou guarda-la");
    guardar(Tamanho).

+!vamosGuardar(gra)[source(Agt)] : true
    <- .print(Agt, " me chamou para guardar a peca grande");
    guardar(gra).