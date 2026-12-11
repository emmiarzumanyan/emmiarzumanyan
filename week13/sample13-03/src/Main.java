//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException {
    int radius;
    double area;

    radius = Input.readData("원의 반지름");   // Call by Value

    area = Compute.calcArea(radius);   // Call by Value

    Output.display("원의 반지름", radius);  // Call by Value
    Output.display("원의 면적", area);    // Call by Value
}