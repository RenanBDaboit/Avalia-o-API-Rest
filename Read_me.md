ESTRATÉGIA DE SEPARAÇÃO SWAGGER E JAVADOC

Foi analizado que para a documentação externa no Swagger era necessário apenas documentar as classes
controllers das entidades e seus endpoints para que desenvolvedores externos possam utilizar a API sem que modifique
o código base. Assim é possível manter o código seguro e disponível para que os stakeholders que não são da
euipe de desenvolvimento utilizem sem correr o risco de alterar o código indevidamente ou então de terem acesso a
dados da estrutura do sistema.

Por outro lado para documentação interna, ou seja para os desenvolvedores que irão manter
o código, era preciso que fosse documentado todas as outras classes para que os responsáveis pelo código consigam
entender o que cada classe, método e atributos significam. Nisso, o tempo de adaptação de um desenvolvedor
para se acostumar com o código novo para ele é reduzido significativamente e tira as dúvidas iniciais do funcionamento
do sistema.
