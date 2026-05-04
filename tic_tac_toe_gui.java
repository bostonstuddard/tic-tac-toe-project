package newPackage;

import java.util.Random;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class tic_tac_toe_gui extends javax.swing.JFrame {

	private JButton[][] cells = new JButton[3][3];
	private String[][] board = new String[3][3];

	private String playerOne;
	private String playerTwo;

	private int playerOneScore = 0;
	private int playerTwoScore = 0;
	private int tiedScore = 0;
	private int playerOneGameWins = 0;
	private int playerTwoGameWins = 0;

	private int playerTurn;
	private int moveCount;
	private Random random = new Random();

	public tic_tac_toe_gui() {
		initComponents();
	}

	private void setupPlayers() {
		playerOne = JOptionPane.showInputDialog(this, "Enter Player 1 name:");
		if (playerOne == null || playerOne.isBlank() == true) {
			playerOne = "Player 1";
		}

		playerTwo = JOptionPane.showInputDialog(this, "Enter Player 2 name:");
		if (playerTwo == null || playerTwo.isBlank() == true) {
			playerTwo = "Player 2";
		}
	}

	private void setupBoardReferences() {
		cells[0][0] = cell00;
		cells[0][1] = cell01;
		cells[0][2] = cell02;
		cells[1][0] = cell10;
		cells[1][1] = cell11;
		cells[1][2] = cell12;
		cells[2][0] = cell20;
		cells[2][1] = cell21;
		cells[2][2] = cell22;
	}

	private void startRound() {
		moveCount = 0;
		clearBoard();

		playerTurn = random.nextInt(2) + 1;

		updateScoreLabel();
		statusLabel.setText(currentPlayerName() + " goes first this round.");
	}

	private void clearBoard() {
		int row;
		int col;

		for (row = 0; row < 3; row++) {
			for (col = 0; col < 3; col++) {
				board[row][col] = "";
				cells[row][col].setText("");
				cells[row][col].setEnabled(true);
			}
		}
	}

	private void handleMove(int row, int col) {
		String mark;
		int winner;
		int response;

		if (board[row][col].isBlank() == false) {
			statusLabel.setText("That space is already used.");
			return;
		}

		if (playerTurn == 1) {
			mark = "X";
		} else {
			mark = "O";
		}

		board[row][col] = mark;
		cells[row][col].setText(mark);
		moveCount = moveCount + 1;

		winner = checkForWinner(board, playerTurn);

		if (winner > 0) {
			finishRound(winner);
			return;
		}

		if (moveCount >= 9) {
			tiedScore = tiedScore + 1;
			updateScoreLabel();

			response = JOptionPane.showConfirmDialog(this, "Round tied. Start next round?", "Tie",
					JOptionPane.YES_NO_OPTION);

			if (response == JOptionPane.YES_OPTION) {
				startRound();
			} else {
				dispose();
			}
			return;
		}

		if (playerTurn == 1) {
			playerTurn = 2;
		} else {
			playerTurn = 1;
		}

		statusLabel.setText("It is now " + currentPlayerName() + "'s turn.");
	}

	private void finishRound(int winner) {
		String winnerName;
		String matchWinner;
		int response;

		disableBoard();

		if (winner == 1) {
			playerOneScore = playerOneScore + 1;
		} else {
			playerTwoScore = playerTwoScore + 1;
		}

		updateScoreLabel();

		if (winner == 1) {
			winnerName = playerOne;
		} else {
			winnerName = playerTwo;
		}

		JOptionPane.showMessageDialog(this, winnerName + " won this round.");

		if (playerOneScore >= 2) {
			playerOneGameWins = playerOneGameWins + 1;
			updateScoreLabel();

			matchWinner = playerOne;

			response = JOptionPane.showConfirmDialog(this,
					matchWinner + " won the best-of-three match.\nPlay another match?", "Match Over",
					JOptionPane.YES_NO_OPTION);

			if (response == JOptionPane.YES_OPTION) {
				resetEntireMatch();
			} else {
				dispose();
			}
			return;
		} else if (playerTwoScore >= 2) {
			playerTwoGameWins = playerTwoGameWins + 1;
			updateScoreLabel();

			matchWinner = playerTwo;

			response = JOptionPane.showConfirmDialog(this,
					matchWinner + " won the best-of-three match.\nPlay another match?", "Match Over",
					JOptionPane.YES_NO_OPTION);

			if (response == JOptionPane.YES_OPTION) {
				resetEntireMatch();
			} else {
				dispose();
			}
			return;
		}

		response = JOptionPane.showConfirmDialog(this, "Start next round?", "Round Over", JOptionPane.YES_NO_OPTION);

		if (response == JOptionPane.YES_OPTION) {
			startRound();
		} else {
			dispose();
		}
	}

	private void disableBoard() {
		int row;
		int col;

		for (row = 0; row < 3; row++) {
			for (col = 0; col < 3; col++) {
				cells[row][col].setEnabled(false);
			}
		}
	}

	private void resetEntireMatch() {
		playerOneScore = 0;
		playerTwoScore = 0;
		tiedScore = 0;
		startRound();
	}

	private String currentPlayerName() {
		if (playerTurn == 1) {
			return playerOne;
		} else {
			return playerTwo;
		}
	}

	private void updateScoreLabel() {
		scoreLabel.setText("Best of 3 | " + playerOne + ": " + playerOneScore + " | " + playerTwo + ": "
				+ playerTwoScore + " | Ties: " + tiedScore + " | Match Wins -> " + playerOne + ": " + playerOneGameWins
				+ ", " + playerTwo + ": " + playerTwoGameWins);
	}

	public static int checkForWinner(String[][] gameBoard, int lastTurn) {
		int col;
		int row;

		for (col = 0; col < 3; col++) {
			if (gameBoard[0][col].isBlank() == false) {
				if (gameBoard[0][col].equals(gameBoard[1][col]) == true) {
					if (gameBoard[0][col].equals(gameBoard[2][col]) == true) {
						return lastTurn;
					}
				}
			}
		}

		for (row = 0; row < 3; row++) {
			if (gameBoard[row][0].isBlank() == false) {
				if (gameBoard[row][0].equals(gameBoard[row][1]) == true) {
					if (gameBoard[row][0].equals(gameBoard[row][2]) == true) {
						return lastTurn;
					}
				}
			}
		}

		if (gameBoard[1][1].isBlank() == false) {
			if (gameBoard[0][0].equals(gameBoard[1][1]) == true) {
				if (gameBoard[0][0].equals(gameBoard[2][2]) == true) {
					return lastTurn;
				}
			}

			if (gameBoard[0][2].equals(gameBoard[1][1]) == true) {
				if (gameBoard[0][2].equals(gameBoard[2][0]) == true) {
					return lastTurn;
				}
			}
		}

		return 0;
	}

	/**
	 * This method is called from within the constructor to initialize the form.
	 * WARNING: Do NOT modify this code. The content of this method is always
	 * regenerated by the Form Editor.
	 */
	@SuppressWarnings("unchecked")
	// <editor-fold defaultstate="collapsed" desc="Generated
	// Code">//GEN-BEGIN:initComponents
	private void initComponents() {

		scoreLabel = new javax.swing.JLabel();
		statusLabel = new javax.swing.JLabel();
		cell00 = new javax.swing.JButton();
		cell01 = new javax.swing.JButton();
		cell02 = new javax.swing.JButton();
		cell10 = new javax.swing.JButton();
		cell11 = new javax.swing.JButton();
		cell12 = new javax.swing.JButton();
		cell20 = new javax.swing.JButton();
		cell21 = new javax.swing.JButton();
		cell22 = new javax.swing.JButton();
		newMatchButton = new javax.swing.JButton();
		quitButton = new javax.swing.JButton();

		setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
		setTitle("Tic Tac Toe");
		addWindowListener(new java.awt.event.WindowAdapter() {
			public void windowOpened(java.awt.event.WindowEvent evt) {
				formWindowOpened(evt);
			}
		});

		scoreLabel.setText("Score");

		statusLabel.setText("Starting game...");

		cell00.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
		cell00.setText(" ");
		cell00.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				cell00ActionPerformed(evt);
			}
		});

		cell01.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
		cell01.setText(" ");
		cell01.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				cell01ActionPerformed(evt);
			}
		});

		cell02.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
		cell02.setText(" ");
		cell02.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				cell02ActionPerformed(evt);
			}
		});

		cell10.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
		cell10.setText(" ");
		cell10.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				cell10ActionPerformed(evt);
			}
		});

		cell11.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
		cell11.setText(" ");
		cell11.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				cell11ActionPerformed(evt);
			}
		});

		cell12.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
		cell12.setText(" ");
		cell12.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				cell12ActionPerformed(evt);
			}
		});

		cell20.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
		cell20.setText(" ");
		cell20.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				cell20ActionPerformed(evt);
			}
		});

		cell21.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
		cell21.setText(" ");
		cell21.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				cell21ActionPerformed(evt);
			}
		});

		cell22.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
		cell22.setText(" ");
		cell22.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				cell22ActionPerformed(evt);
			}
		});

		newMatchButton.setText("New Match");
		newMatchButton.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				newMatchButtonActionPerformed(evt);
			}
		});

		quitButton.setText("Quit");
		quitButton.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(java.awt.event.ActionEvent evt) {
				quitButtonActionPerformed(evt);
			}
		});

		javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
		getContentPane().setLayout(layout);
		layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addComponent(scoreLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
						Short.MAX_VALUE)
				.addComponent(statusLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE,
						Short.MAX_VALUE)
				.addGroup(layout.createSequentialGroup().addContainerGap()
						.addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
								.addGroup(layout.createSequentialGroup()
										.addComponent(cell00, javax.swing.GroupLayout.PREFERRED_SIZE, 90,
												javax.swing.GroupLayout.PREFERRED_SIZE)
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
										.addComponent(cell01, javax.swing.GroupLayout.PREFERRED_SIZE, 90,
												javax.swing.GroupLayout.PREFERRED_SIZE)
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
										.addComponent(cell02, javax.swing.GroupLayout.PREFERRED_SIZE, 90,
												javax.swing.GroupLayout.PREFERRED_SIZE))
								.addGroup(layout.createSequentialGroup()
										.addComponent(cell10, javax.swing.GroupLayout.PREFERRED_SIZE, 90,
												javax.swing.GroupLayout.PREFERRED_SIZE)
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
										.addComponent(cell11, javax.swing.GroupLayout.PREFERRED_SIZE, 90,
												javax.swing.GroupLayout.PREFERRED_SIZE)
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
										.addComponent(cell12, javax.swing.GroupLayout.PREFERRED_SIZE, 90,
												javax.swing.GroupLayout.PREFERRED_SIZE))
								.addGroup(layout.createSequentialGroup()
										.addComponent(cell20, javax.swing.GroupLayout.PREFERRED_SIZE, 90,
												javax.swing.GroupLayout.PREFERRED_SIZE)
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
										.addComponent(cell21, javax.swing.GroupLayout.PREFERRED_SIZE, 90,
												javax.swing.GroupLayout.PREFERRED_SIZE)
										.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
										.addComponent(cell22, javax.swing.GroupLayout.PREFERRED_SIZE, 90,
												javax.swing.GroupLayout.PREFERRED_SIZE))
								.addGroup(layout.createSequentialGroup()
										.addComponent(newMatchButton, javax.swing.GroupLayout.PREFERRED_SIZE, 138,
												javax.swing.GroupLayout.PREFERRED_SIZE)
										.addGap(18, 18, 18).addComponent(quitButton,
												javax.swing.GroupLayout.PREFERRED_SIZE, 138,
												javax.swing.GroupLayout.PREFERRED_SIZE)))
						.addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));

		layout.linkSize(javax.swing.SwingConstants.HORIZONTAL,
				new java.awt.Component[] { cell00, cell01, cell02, cell10, cell11, cell12, cell20, cell21, cell22 });

		layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] { newMatchButton, quitButton });

		layout.setVerticalGroup(
				layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
						.addGroup(layout.createSequentialGroup().addContainerGap().addComponent(scoreLabel)
								.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
								.addComponent(statusLabel).addGap(18, 18, 18)
								.addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
										.addComponent(cell00, javax.swing.GroupLayout.DEFAULT_SIZE, 78, Short.MAX_VALUE)
										.addComponent(cell01, javax.swing.GroupLayout.DEFAULT_SIZE,
												javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
										.addComponent(cell02, javax.swing.GroupLayout.DEFAULT_SIZE,
												javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
								.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
								.addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
										.addComponent(cell10, javax.swing.GroupLayout.DEFAULT_SIZE, 78, Short.MAX_VALUE)
										.addComponent(cell11, javax.swing.GroupLayout.DEFAULT_SIZE,
												javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
										.addComponent(cell12, javax.swing.GroupLayout.DEFAULT_SIZE,
												javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
								.addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
								.addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
										.addComponent(cell20, javax.swing.GroupLayout.DEFAULT_SIZE, 78, Short.MAX_VALUE)
										.addComponent(cell21, javax.swing.GroupLayout.DEFAULT_SIZE,
												javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
										.addComponent(cell22, javax.swing.GroupLayout.DEFAULT_SIZE,
												javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
								.addGap(18, 18, 18)
								.addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
										.addComponent(newMatchButton).addComponent(quitButton))
								.addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));

		layout.linkSize(javax.swing.SwingConstants.VERTICAL,
				new java.awt.Component[] { cell00, cell01, cell02, cell10, cell11, cell12, cell20, cell21, cell22 });

		pack();
		setLocationRelativeTo(null);
	}// </editor-fold>//GEN-END:initComponents

	private void cell00ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_cell00ActionPerformed
		handleMove(0, 0);
	}// GEN-LAST:event_cell00ActionPerformed

	private void cell01ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_cell01ActionPerformed
		handleMove(0, 1);
	}// GEN-LAST:event_cell01ActionPerformed

	private void cell02ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_cell02ActionPerformed
		handleMove(0, 2);
	}// GEN-LAST:event_cell02ActionPerformed

	private void cell10ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_cell10ActionPerformed
		handleMove(1, 0);
	}// GEN-LAST:event_cell10ActionPerformed

	private void cell11ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_cell11ActionPerformed
		handleMove(1, 1);
	}// GEN-LAST:event_cell11ActionPerformed

	private void cell12ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_cell12ActionPerformed
		handleMove(1, 2);
	}// GEN-LAST:event_cell12ActionPerformed

	private void cell20ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_cell20ActionPerformed
		handleMove(2, 0);
	}// GEN-LAST:event_cell20ActionPerformed

	private void cell21ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_cell21ActionPerformed
		handleMove(2, 1);
	}// GEN-LAST:event_cell21ActionPerformed

	private void cell22ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_cell22ActionPerformed
		handleMove(2, 2);
	}// GEN-LAST:event_cell22ActionPerformed

	private void newMatchButtonActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_newMatchButtonActionPerformed
		resetEntireMatch();
	}// GEN-LAST:event_newMatchButtonActionPerformed

	private void quitButtonActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_quitButtonActionPerformed
		System.exit(0);
	}// GEN-LAST:event_quitButtonActionPerformed

	private void formWindowOpened(java.awt.event.WindowEvent evt) {// GEN-FIRST:event_formWindowOpened
		setupBoardReferences();
		setupPlayers();
		startRound();
	}// GEN-LAST:event_formWindowOpened

	public static void main(String args[]) {
		/* Set the Nimbus look and feel */
		// <editor-fold defaultstate="collapsed" desc=" Look and feel setting code
		// (optional) ">
		/*
		 * If Nimbus (introduced in Java SE 6) is not available, stay with the default
		 * look and feel. For details see
		 * http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html
		 */
		try {
			for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
				if ("Nimbus".equals(info.getName())) {
					javax.swing.UIManager.setLookAndFeel(info.getClassName());
					break;
				}
			}
		} catch (ClassNotFoundException ex) {
			java.util.logging.Logger.getLogger(tic_tac_toe_gui.class.getName()).log(java.util.logging.Level.SEVERE,
					null, ex);
		} catch (InstantiationException ex) {
			java.util.logging.Logger.getLogger(tic_tac_toe_gui.class.getName()).log(java.util.logging.Level.SEVERE,
					null, ex);
		} catch (IllegalAccessException ex) {
			java.util.logging.Logger.getLogger(tic_tac_toe_gui.class.getName()).log(java.util.logging.Level.SEVERE,
					null, ex);
		} catch (javax.swing.UnsupportedLookAndFeelException ex) {
			java.util.logging.Logger.getLogger(tic_tac_toe_gui.class.getName()).log(java.util.logging.Level.SEVERE,
					null, ex);
		}
		// </editor-fold>

		/* Create and display the form */
		java.awt.EventQueue.invokeLater(new Runnable() {
			public void run() {
				new tic_tac_toe_gui().setVisible(true);
			}
		});
	}

	// Variables declaration - do not modify//GEN-BEGIN:variables
	private javax.swing.JButton cell00;
	private javax.swing.JButton cell01;
	private javax.swing.JButton cell02;
	private javax.swing.JButton cell10;
	private javax.swing.JButton cell11;
	private javax.swing.JButton cell12;
	private javax.swing.JButton cell20;
	private javax.swing.JButton cell21;
	private javax.swing.JButton cell22;
	private javax.swing.JButton newMatchButton;
	private javax.swing.JButton quitButton;
	private javax.swing.JLabel scoreLabel;
	private javax.swing.JLabel statusLabel;
	// End of variables declaration//GEN-END:variables
}