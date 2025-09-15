package nine;

import java.util.Random;

public class StopWatch {
	private long startTime;
	private long endTime;

	public long getStartTime() {
		return startTime;
	}

	public long getEndTime() {
		return endTime;
	}

	StopWatch() {
		startTime = System.currentTimeMillis();
	}

	void start() {
		startTime = System.currentTimeMillis();
	}

	void stop() {
		endTime = System.currentTimeMillis();
	}

	long getElapsedTime() {
		return endTime - startTime;
	}

	public static void main(String[] args) {
		Random rd = new Random();
		StopWatch sw = new StopWatch();
		int[] arr = new int[100000];

		for (int i = 0; i < 100000; i++) {
			arr[i] = rd.nextInt();
		}
		sw.start();
		for (int i = 0; i < arr.length - 1; i++) {
			int indexMin = i;

			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[indexMin]) {
					indexMin = j;
				}
			}

			int temp = arr[i];
			arr[i] = arr[indexMin];
			arr[indexMin] = temp;
		}
		sw.stop();
		System.out.println(sw.getElapsedTime());

	}

}
