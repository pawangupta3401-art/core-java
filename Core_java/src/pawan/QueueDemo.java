package pawan;

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {

	public static void main(String[] args) {
		
		Queue<String> queue = new LinkedList<>();
		
		queue.add("pawan");
		queue.add("Anil");
		queue.add("pawan");
		
		System.out.println(queue);

	}

}
