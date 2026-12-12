/*
Dado String[] comandos = {"ADD:15", "SUB:4", "MUL:3", "INV:99", "SUB:2"}; e um acumulador inicial int total = 10;,
percorra o array, separe o texto antes e depois de ":", converta o número para int com Integer.parseInt() e atualize
total para "ADD", "SUB" e "MUL", ignorando comandos desconhecidos no default.
 */

class Exercicio2Java {
    public static void main(String[] args){
        String[] comandos = {"ADD:15", "SUB:4", "MUL:3", "INV:99", "SUB:2"};
        int total = 10;
        for (String cmd : comandos){
            String[] partes = cmd.split(":");
            switch(partes[0]){
                case "ADD":
                    total += Integer.parseInt(partes[1]);
                    break;
                case "SUB":
                    total -= Integer.parseInt(partes[1]);
                    break;
                case "MUL":
                    total *= Integer.parseInt(partes[1]);
                    break;
                default:
                    break;
            }
        }
        System.out.println("Total final: " + total);
    }
}