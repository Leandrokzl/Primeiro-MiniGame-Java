/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package redes.minigame;

/**
 *
 * @author Leandro
 */


import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class GamePanel extends JPanel implements KeyListener {
    
    // Posição e dimensões do quadrado
    private int quadradoX = 50;
    private int quadradoY = 50;
    private final int larguraQuadrado = 50;
    private final int alturaQuadrado = 50;

    // Construtor
    public GamePanel() {
        setFocusable(true);
        addKeyListener(this);
    }
    
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Define a cor de fundo do painel (opcional)
        setBackground(Color.BLUE);
        
        // Define a cor de desenho do quadrado
        g.setColor(Color.WHITE);
        
        // Desenha o quadrado na posição atual
        g.fillRect(quadradoX, quadradoY, larguraQuadrado, alturaQuadrado);
    }

    // Método que lida com as teclas pressionadas
    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        
        // Obter as dimensões do painel (janela) para a colisão
        int larguraTela = getWidth();
        int alturaTela = getHeight();

        if (keyCode == KeyEvent.VK_W) { // Cima
            if (quadradoY - 5 >= 0) {
                quadradoY -= 5;
            }
        } else if (keyCode == KeyEvent.VK_S) { // Baixo
            if (quadradoY + alturaQuadrado + 5 <= alturaTela) {
                quadradoY += 5;
            }
        } else if (keyCode == KeyEvent.VK_A) { // Esquerda
            if (quadradoX - 5 >= 0) {
                quadradoX -= 5;
            }
        } else if (keyCode == KeyEvent.VK_D) { // Direita
            if (quadradoX + larguraQuadrado + 5 <= larguraTela) {
                quadradoX += 5;
            }
        }
        
        // Solicita ao painel para redesenhar a tela com a nova posição
        repaint();
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        // Não é necessário implementar para este jogo
    }
    
    @Override
    public void keyTyped(KeyEvent e) {
        // Não é necessário implementar para este jogo
    }
}
