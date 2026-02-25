public class stack{
			int arr[];
			int top;
			int capacity;
			stack(int size){
			arr = new int [size];
			capacity=size;
			top=-1;
		
		}
	
public static void main (String[]args){
	stack mystack = new stack(4);
		mystack.push(30);
	}
		boolean isfull() {
				return top +1 == capacity;
		}
		void push (int x){
			if (isfull( )) {
				System.out.println ("stack is full");
				} else {
				top ++;
				arr[top]=x;
				System.out.println ("added: "+x);
			}
		}
		