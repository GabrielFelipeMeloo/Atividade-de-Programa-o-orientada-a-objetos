# Trabalho Prático: O Desafio da Concorrência na AMATUR


Link para redirecionamento dos código: [Acessar o código](Codigo_e_imagens/Codigo)

## 1. Print do console mostrando o erro de Overbooking (Parte I)

<p align="center">
  <img src="Codigo_e_imagens/Imagens/erro_overbooking.png" width="700">
</p>

Como pode ser visto na imagem, o código sem as medidas de segurança e tratamento resultaram em um sistema sem sincronização permitiu que mais de 5 passagens fossem vendidas, resultando em assentos negativos (-1). Isso ocorreu porque múltiplas threads verificaram a disponibilidade ao mesmo tempo, todas passaram pela verificação, e todas decrementaram o contador, causando overbooking que é um erro de negócio.

---

## 2. Explicação de como o `synchronized` resolveu a inconsistência de dados

O `synchronized` garante que apenas uma thread por vez execute o bloco crítico do código. Ao envolver a verificação e o decremento dos assentos em um bloco `synchronized(this)`, tornamos a operação atômica. Isso significa que uma thread só pode verificar e decrementar após a outra terminar completamente, impedindo que múltiplas threads vendam o mesmo assento, consequentemente evitando overbooking.

---

## 3. Explicação de como o `wait/notify` economiza CPU evitando busy-waiting

Sem `wait/notify`, uma thread que não encontra assentos disponíveis ficaria em loop verificando constantemente se há vagas (busy-waiting), consumindo CPU inutilmente.

Com `wait()`, a thread entra em estado de espera passiva e libera o lock, não consumindo CPU. Quando um cancelamento ocorre, `notifyAll()` acorda as threads em espera, que então competem novamente pelo lock e verificam se há assentos disponíveis.

---

## 4. Resultado Final

<p align="center">
  <img src="Codigo_e_imagens/Imagens/concorrencia.jpg" width="700">
</p>

Com todas as soluções implementadas (synchronized, wait/notify e Semaphore), o código/sistema funciona corretamente: apenas 5 passagens são vendidas, agentes aguardam por cancelamentos quando não há vagas(como na imagem acima), e no máximo 3 agentes acessam o sistema simultaneamente.
