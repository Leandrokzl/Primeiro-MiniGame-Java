/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package redes.minigame;

/**
 *
 * @author Leandro
 */

import javax.swing.JFrame;
public class MiniGame extends JFrame {

    public MiniGame() {
        // Título da janela
        super("Meu Primeiro Mini Game");
        
        // Define o tamanho da janela
        setSize(800, 600);
        
        // Define o que acontece quando o usuário fecha a janela
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Centraliza a janela na tela
        setLocationRelativeTo(null);
        // Adiciona uma instância do GamePanel na sua janela
       
         // ... seu código anterior ...
        
        GamePanel panel = new GamePanel();
        add(panel);
         // Adiciona o listener de teclado ao painel
        addKeyListener(panel);
        // Adicione isso no construtor de MiniGame
        setFocusable(true);
        // Torna a janela visível
        setVisible(true);
    }

    public static void main(String[] args) {
        // Cria uma instância da nossa classe MiniGame
        new MiniGame();
    }
}
