package com.stack;

import java.util.Scanner;
import java.util.Stack;

public class StackPractice {

	// stack is just like think about it as a stack of plates and the last
	// plate kept is removed first

	public void calling() {

//		System.out.println();
//		this.reverseString();
//
//		System.out.println();
//		this.stackBrackets();
//
//		System.out.println();
//		this.reverseString1();
//
//		System.out.println();
//		this.conversion();
//
//		System.out.println();
//		System.out.println();
//		this.postfix();
//		
//		System.out.println();
//		this.postEcaluatioin();
//		
//		System.out.println();
//		this.checkRightlargest();
		
		System.out.println();
		this.tcssum();

	}

	public void stackLearn() {

		Stack<Integer> st = new Stack<Integer>();

		st.push(34);
		st.push(45);
		st.push(67);
		st.push(65);
		st.push(89);

		st.pop();
		System.out.println(st);

		// one element got removed

		System.out.println(st.peek() - 1);

		// top element of the stack gets printed

		System.out.println(st.isEmpty());
		// is empty checks is the stack empty or not

		System.out.println("Size: " + st.size());

		// Size gievs like how many elements are stored in the stack

		System.out.println(st.search(45));
		// it basically find the position of the element from the top

		System.out.println("------------------------");

		// traversing the stack using for loop and for each loop

//		for(int i = 0 ; i < st.size(); i++) {
//			System.out.println(st.get(i));
//		}

		for (Integer sy : st) {
			System.out.println(sy);
		}

	}

	// problems on stack

	public void reverseString() {

		String name = "Dnyanesh";

		Stack<Character> r = new Stack<>();

		// traverse string and push in the stack
		for (int i = 0; i < name.length(); i++) {
			char ch = name.charAt(i);
			r.push(ch);
		}

		System.out.println("Reverse the string");
		while (!r.isEmpty()) {
			System.out.print(r.pop());
		}

	}

	// stack problem for the brackets

	public void stackBrackets() {

		String br = "({]})";

		Stack<Character> st = new Stack<>();
		boolean balanced = true;

		for (int i = 0; i < br.length(); i++) {

			char ch = br.charAt(i);

			// condition for opening bracket and closing bracket ,
			// opening bracket push and closing bracket pop
			// the top is the stack element

			if (ch == '(' || ch == '{' || ch == '[') {
				st.push(ch);
			}
			if (ch == ')' || ch == ']' || ch == '}') {

				// and also check the stack element ie the top compare it

				// if the first element is this and the stack is empty then

				if (st.isEmpty()) {
					System.out.println("The brackets are not matched...");
					balanced = false;
					break;
				}

				// if not empty then set the top
				char top = st.peek();

				if ((ch == ')' && top == '(') || (ch == '}' && top == '{') || (ch == ']' && top == '[')) {

					st.pop();
				} else {
					balanced = false;
					break;
				}
			}

		}

		if (!st.isEmpty()) {
			balanced = false;
		}

		if (balanced) {
			System.out.println("The Brackets are balanced ....");
		} else {
			System.out.println("The Brackets are not empty...");
		}
	}

	public void reverseString1() {

		String name = "JAVA";

		Stack<Character> str = new Stack<>();

		// first push and when you pop it , it will become automatically reversed

		for (int i = 0; i < name.length(); i++) {

			char ch = name.charAt(i);

			str.push(ch);

		}
		System.out.print("Reverse String is : ");
		while (!str.isEmpty()) {
			System.out.print(str.pop());
		}

	}

	// number to binary conversion using the stack

	public void conversion() {

		int a = 121;

		// 1 2 4 8 16 32 64 128 256

		Stack<Integer> in = new Stack<>();

		// storing the reminders in the stack will give the binary representation.
		// we dont required the for loop here but to check the number should be greater
		// than 0

		while (a > 0) {

			int r = a % 2;

			in.push(r);

			a = a / 2; // this will give the next number to divide.
		}
		System.out.println("The binary form of the number is as follows : ");
		while (!in.isEmpty()) {

			System.out.print(in.pop());
		}

	}

	// Infix and Postfix problem

	public int precedence(char ch) {

		if (ch == '+' || ch == '-') {
			return 1;
		}
		if (ch == '*' || ch == '/') {
			return 2;
		}
		return 0;
	}

	public void postfix() {

		String exp = "A+B*C";

		String real = "";

		Stack<Character> chi = new Stack<>();

		// we want ABC*+ , * come first because it has the higher precedence

		for (int i = 0; i < exp.length(); i++) {

			char ch = exp.charAt(i);

			if (ch != '+' && ch != '*' && ch != '-' && ch != '/') {

				real = real + ch;

			} else {

				// and then also the string is not empty

				while (!chi.isEmpty() && this.precedence(ch) <= this.precedence(chi.peek())) {

					// 1<= 2 asel the current element

					// directly add with the string

					real = real + chi.pop();
					// the loop will continue until the stack is empty
				}

				chi.push(ch);

			}

		}

		// now pop the remaining elements and attach to the string

		while (!chi.isEmpty()) {
			real = real + chi.pop();
		}

		System.out.println(real);
	}

//	Infix to Postfix
//	Postfix Evaluation
//	Next Greater Element
//	Monotonic Stack

	public void postEcaluatioin() {

		String sp = "23+";

		char[] arr = sp.toCharArray();

		int total = 0;

		Stack<Integer> rr = new Stack<Integer>();

		for (int i = 0; i < arr.length; i++) {

			char ch = arr[i];

			if ('0' <= ch && ch <= '9') {
				rr.push(ch - '0');
			} else {

				if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
					int b = (Integer) rr.pop();

					int a = (Integer) rr.pop();

					if (ch == '+') {

						total = a + b;
					}

					else if (ch == '-') {

						total = a - b;
					}

					else if (ch == '*') {

						total = a * b;
					}

					else if (ch == '/') {

						total = a / b;
					}

					rr.push(total);
				}

			}

		}
		
		
		System.out.println(total);
	}
	
	
	public void checkRightlargest() {
		
		int[] arr = {2, 1, 3, 5, 4};
		
		Stack<Integer> iss = new Stack<Integer>();
		
		// elements stored
		
		// to use the stack to remember the elements
		
		//lets parse with each element
		
		int big = 0 ;
		
		for(int i = 0 ; i < arr.length; i++) {
			
			
			for(int j = 0 ; j < arr.length; j++) {
				
				if(arr[i] == arr[j]) {
					continue;
					
					
				}
				else {
					
					iss.push(arr[j]);
					
					if(!iss.isEmpty()) {
						big = iss.peek();
						
						if(big <= arr[j]) {
							 big = arr[j];
							 break;
						}
					}
					
				}
				
			}
			
			
		}
		
		System.out.println(big);
		
	}
	
	
	public void tcssum() {
		
		// to take the consonants in the stack and take input from the user and pop that much
		
		Stack<Character> st = new Stack<Character>();
		
		Scanner sc = new Scanner(System.in);
		
		// to store all the consonants in the stack;
		
		for(char  i = 'a' ; i <= 'z'; i++) {
			
			
			if(i == 'a' || i == 'e' || i == 'i' || i == 'o' || i == 'u') {
				continue;
			}
			else {
				st.push(i);
			}
		}
		
		int a = sc.nextInt();
		
		for(int i = 1 ; i <=a; i++) {
			st.pop();
			
		}
		System.out.println(st);
	}

}
