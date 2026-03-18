import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        ArrayList<String> tarefa = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        int opcao = 0;

        boolean continuar = true;

        while (continuar){
            try {
                System.out.println("\noque voçê quer fazer?\nAdicionar tarefa- 1\nMostrar tarefa - 2\nDeletar tarefa - 3\nSair - 4\n");
                opcao = input.nextInt();
                input.nextLine();
            } catch (Exception e){
                System.out.println("Digite apenas numeros!!!");
                input.nextLine();
                continue;
            }


            switch (opcao){
                case 1:
                    System.out.println ("\nAdicionarr tarefa \n");
                    String novatarefa = input.nextLine();
                    tarefa.add(novatarefa);
                break;
                case 2:
                    System.out.println ("\n--- MINHA LISTA DE TAREFAS ---\n");
                    if(tarefa.isEmpty()){
                        System.out.println("\nNenhuma tarefa foi encontrada.\n");
                    } else {
                        for (int i = 0; i < tarefa.size(); i++){
                            System.out.println("📌 " + (i + 1) + " -  " + tarefa.get(i));
                        }
                    }
                break;
                case 3:
                    boolean dele = true;
                    while (dele) {
                        int voltar = 0;
                        try {
                            System.out.println("\ndeseja deletar uma tarefa?\n 1 = sim | 2 = nao (voltar)");
                            voltar = input.nextInt();
                            input.nextLine();
                        } catch (Exception e){
                            System.out.println("Digite apenas numeros!!!");
                            input.nextLine();
                            continue;
                        }

                        if (voltar == 2){
                            dele = false;
                        }else {
                            System.out.println("Qual tarefa deseja deletar?");
                            int indice = input.nextInt();
                            input.nextLine();

                            if (indice > 0 && indice <= tarefa.size()) {
                                tarefa.remove(indice - 1);
                                System.out.println("Tarefa removida!!!\n");
                                dele = false;
                            } else {
                                System.out.println("\nNão existe esta tarefa!!!\n");
                            }
                        }


                    }
                break;
                case 4:
                    System.out.println ("\nsaindo vlw!!\n");
                    continuar = false;
                break;
                default:
                    System.out.println("Operação invalida");
                break;

            }
        }
        input.close();
    }
}