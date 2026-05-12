// Review complete for Set 3
// Ready for full processor project
public class Main {

public static void main(String[] args) {

Patient p = new Patient("Dilip", 65, new int[][]{{85, 120}, {72, 95}});

System.out.println("Patient Risk: " + p.calculateRisk());

Investment inv = new Investment(100000.0, new double[][]{{12.5, 8.0}, {15.0, 10.5}});

System.out.println("Investment Total Return: " + inv.calculateTotalReturn());

}

}

class Patient {

String name;

int age;

int[][] vitals;

public Patient(String n, int a, int[][] v) {

name = n;

age = a;

vitals = v;

}

public double calculateRisk() {

double total = 0;

for (int i = 0; i < vitals.length; i++) {

total += vitals[i][0];

}

return total / vitals.length;

}

}

class Investment {

double budget;

double[][] returns;

public Investment(double b, double[][] r) {

budget = b;

returns = r;

}

public double calculateTotalReturn() {

double total = 0;

for (int i = 0; i < returns.length; i++) {

for (int j = 0; j < returns[i].length; j++) {

total += returns[i][j];

}

}

return (budget * total / 100) / returns.length;

}

}