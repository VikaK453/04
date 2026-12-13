package org.example;

import java.util.Scanner;
import java.util.Arrays;

public class Main4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        Event[] events = new Event[n];
        for (int i = 0; i < n; i++) {
            int time = scanner.nextInt();
            String id = scanner.next();
            events[i] = new Event(time, id, i);
        }

        Arrays.sort(events);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(events[i].time).append("(").append(events[i].id).append(")");
            if (i < n - 1) sb.append(", ");
        }
        System.out.print(sb);
    }
}

class Event implements Comparable<Event> {
    int time;
    String id;
    int originalIndex;

    public Event(int time, String id, int originalIndex) {
        this.time = time;
        this.id = id;
        this.originalIndex = originalIndex;
    }

    @Override
    public int compareTo(Event other) {
        if (this.time != other.time) {
            return Integer.compare(this.time, other.time);
        }
        return Integer.compare(this.originalIndex, other.originalIndex);
    }
}
