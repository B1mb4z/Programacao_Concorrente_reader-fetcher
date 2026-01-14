Sistema de Busca Paralela em Ficheiros
Este projeto implementa um sistema de busca paralela de nomes em múltiplos ficheiros utilizando threads em Java. O sistema consiste em produtores que leem ficheiros e consumidores que procuram um nome específico.

Componentes principais:
Buffer: Gerencia uma fila compartilhada entre produtores e consumidores com sincronização para controle de acesso concorrente.

Produtor: Lê linhas de um ficheiro e coloca cada item (nome, ficheiro, número da linha) no buffer.

Consumidor: Retira itens do buffer e procura pelo nome alvo, parando o sistema quando encontra.

Item: Representa uma entrada com nome, ficheiro de origem e número da linha.

Main: Inicia 9 produtores (um por ficheiro) e 3 consumidores para buscar um nome específico.

Funcionamento:
Os produtores leem ficheiros simultaneamente enquanto os consumidores processam os itens. Quando um consumidor encontra o nome, ativa um sinal de parada que interrompe todos os threads. O buffer tem capacidade máxima de 20 itens para controle de memóri