package com.source.algo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.PriorityQueue;

public class SlidingWindowMax {

	static int data[]= {1,2,3,4,5,6,7,8,9,10};//3 4 5 6 7 8 9 10 
	static int k=3;
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		naiveIterativeMethod(data,data.length ,k);
		priorityQueueMethod(data,data.length ,k);
	}
	
	public static void naiveIterativeMethod(int data[],int n,int k) {
		System.out.println();
		for(int i=0;i<=n-k;i++) {
			int Max = data[i];
			for(int j= 1;j<k;j++) {
			if(data[i+j]>Max) {
				Max = data[i+j];
			}
		   }
		   System.out.print(Max+" ");
		}
	}
	
	public static void priorityQueueMethod(int data[],int n,int k) {
		PriorityQueue<Integer> queue = new PriorityQueue<Integer>(Collections.reverseOrder());
		ArrayList<Integer> out = new ArrayList<Integer>();
		
		int i=0;
		
		while(i<k) {
			queue.add(data[i++]);
		}	
		
		out.add(queue.peek());
		queue.remove(data[0]);
		
		while(i<n) {
			
			queue.add(data[i]);
			out.add(queue.peek());
			queue.remove(data[i-k+1]);
			i++;
			
		}
		System.out.println();
		for(int m:out) {
			System.out.print(m+" ");
		}
		
	}
	
	public static void deQueueMethod(int data[],int n,int k) {
		
	}
	

}
