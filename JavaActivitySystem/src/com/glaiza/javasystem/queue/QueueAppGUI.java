
package com.glaiza.javasystem.queue;

class QueueAppGUI {

    private int maxSize;
    private int[] queueArray;
    private int front;
    private int rear;
    private int nItems;

    public QueueAppGUI(int size) {
        maxSize = size;
        queueArray = new int[maxSize];
        front = 0;
        rear = -1;
        nItems = 0;
    }

    // ENQUEUE
    public boolean enqueue(int value) {

        if (isFull()) {
            return false;
        }

        if (rear == maxSize - 1) {
            rear = -1;
        }

        queueArray[++rear] = value;
        nItems++;

        return true;
    }

    // DEQUEUE
    public int dequeue() {

        if (isEmpty()) {
            return -1;
        }

        int temp = queueArray[front++];

        if (front == maxSize) {
            front = 0;
        }

        nItems--;

        return temp;
    }

    // PEEK
    public int peek() {

        if (isEmpty()) {
            return -1;
        }

        return queueArray[front];
    }

    // CHECK IF EMPTY
    public boolean isEmpty() {
        return nItems == 0;
    }

    // CHECK IF FULL
    public boolean isFull() {
        return nItems == maxSize;
    }

    // DISPLAY QUEUE
    public String displayString() {

        if (isEmpty()) {
            return "Queue is empty!";
        }

        StringBuilder sb = new StringBuilder("Front -> [ ");

        for (int i = 0; i < nItems; i++) {
            int index = (front + i) % maxSize;
            sb.append(queueArray[index]).append(" ");
        }

        sb.append("] <- Rear");

        return sb.toString();
    }
}
