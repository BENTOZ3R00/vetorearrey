import javax.swing.JOptionPane;
public class Vetorarrey {

    public static void main(String[] args) {
        String[] filmes = new String[]{
        "Vingadores",
        "series games off thrones",
        "a cupula sangrenta",
        "sair"
       
        };
        // monta a lista com for 
        String lista = "Filmes disponiveis: \n\n";
    for (int  i = 0; i < filmes.length; i++) {
        lista = lista + i + " - " + filmes [i] + "\n";
    }
       // mostra a lista em uma janela 
     JOptionPane.showMessageDialog(null, lista);
        String escolha = JOptionPane.showInputDialog("Digite o numero do filme:");
        int opcao = Integer.parseInt(escolha);
     
     if (opcao >= 0 && opcao < filmes.length){
         
     
     JOptionPane.showMessageDialog(null,"Voce escolheu : " + filmes[opcao]);
    }else { 
    JOptionPane.showMessageDialog(null, "Opição invalida");
}
        

    }
}
