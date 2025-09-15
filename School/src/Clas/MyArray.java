package Clas;

		public class MyArray {
			int capacity=3, size=0;
			int[]ary = new int[capacity];
			
			int getCapacity() {return capacity;}
			int getSize() {return size;}
			void append(int a) {
				
						;}	//추가
			int shrink() {return size;}	//수축
			int delete() {
				for(int j = 0; j < 5; j++) { 
					  ary[j] = j+1;
					 }
					 
					 for(int i = 1; i < ary.length-1; i++) { 
					  ary[i] = ary[i+1];  
					  size++; 
					 }
				return ;}	//삭제
		
			
			
			public static void main(String[] args) {
				MyArray arr = new MyArray();
				
				arr.append(3);
				arr.append(5);
				System.out.println("용량 : " + arr.getCapacity() + ", 사이즈 : " + arr.getSize());
				arr.append(6);
				arr.append(7);
				System.out.println("용량 : " + arr.getCapacity() + ", 사이즈 : " + arr.getSize());
				int x = arr.delete();
				System.out.println("데이터 : " + x);
				arr.delete(); arr.delete();
				System.out.println("용량 : " + arr.getCapacity() + ", 사이즈 : " + arr.getSize());
				arr.shrink();
				System.out.println("용량 : " + arr.getCapacity() + ", 사이즈 : " + arr.getSize());
				x = arr.delete();
				System.out.println("데이터 : " + x);
			}	
		}


	}

}
