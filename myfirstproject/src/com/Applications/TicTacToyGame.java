package com.Applications;

import java.util.Scanner;

public class TicTacToyGame {
	static Scanner sc = new Scanner(System.in);

	static char[][] box = { { ' ', ' ', ' ' }, { ' ', ' ', ' ' }, { ' ', ' ', ' ' } };
	static char player = 'x';

	public static void displaygameboard() {
		//System.out.println("   0   1   2");
		System.out.println("----------");
		int rowindex = 0;
		for (char[] row : box) {// for accecing each row
			System.out.print("| "); //for row printing
			for (char col : row) {  // for accesing each element in row
				System.out.print( col+"| "); // for column printing
				}
			System.out.println();
			System.out.println("----------");
			//rowindex++;
		}
	}
public static void main(String[] args) {
		boolean flag = true;
		while (flag) {
			displaygameboard();
			System.out.println("Enter the row: ");
			int row = sc.nextInt();
			System.out.println("Enter the column: ");
			int col = sc.nextInt();
			if (row < 0 || row > 2 || col < 0 || col > 2 || box[row][col] != ' ') {
				System.out.println("invalid move!!");
				System.out.println("paly again");
				continue;
			}
			box[row][col] = player;
			if (iswin()) {
				System.out.println("=======================");
				displaygameboard();
				System.out.println(player + "you won the game..");
				break;
			}
			if (isdraw()) {
				displaygameboard();
				System.out.println("draw match....");
				break;
			}
			player = player == 'x' ? 'o' : 'x';
		}
	}

	static boolean iswin() {
		// for row
		for (int i = 0; i <= 2; i++) {
			if (box[i][0] == player && box[i][1] == player && box[i][2] == player) {
				return true;
			}
		}
		for (int i = 0; i <= 2; i++) {
			// for column
			if (box[0][i] == player && box[1][i] == player && box[2][i] == player) {
				return true;
			}
		}//for diagonal  check
		if (box[0][2] == player && box[1][1] == player && box[2][0] == player) {
			return true;
		}
		if(box[0][0]==player &&box[1][1]==player&&box[2][2]==player) {
			return true;
		}
		return false;
	}

	public static boolean isdraw() {
		for (char[] c : box) {
			for (char c1 : c) {
				if (c1 == ' ') {
					return false;
				}
			}
		}
		return true;

	}
}
