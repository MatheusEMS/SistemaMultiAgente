
!start.


+!start : true <- .print("Guardo peças pequenas").

+peca(Tamanho) : Tamanho = peq
    <- .print("percebi uma peca ", Tamanho, " e vou guarda-la");
    guardar(Tamanho).

+peca(Tamanho) : Tamanho = gra
    <- .print("percebi uma peca ", Tamanho, " e vou chamar r2 para me ajudar a guarda-la");
    .send(r2,achieve,vamosGuardar(Tamanho)).