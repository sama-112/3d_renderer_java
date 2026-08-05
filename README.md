Java 3D Renderer

A simple interactive 3D wireframe renderer built from scratch using Java Swing and Java2D.

The program represents 3D objects using vertices, triangles, and quadrilaterals. It applies rotation matrices to each vertex and projects the transformed coordinates onto a 2D canvas.

![3D Renderer tetra Demo](tetra.gif)


![3D Renderer house Demo](house.gif)

Features
Render a cube, tetrahedron, or house
Rotate objects horizontally and vertically using sliders
Custom matrix multiplication and vertex transformations
Wireframe rendering with Java2D Path2D
Simple graphical interface built with Java Swing
How It Works

Each object is defined using 3D vertices connected into triangular or square faces. Horizontal and vertical rotation matrices are combined and applied to every vertex. The transformed x and y coordinates are then drawn onto the screen as a 2D wireframe.

Running the Project
Clone the repository:
git clone https://github.com/sama-112/java_3d_renderer-.git
Enter the project directory:
cd java_3d_renderer-
Compile the program:
javac Main.java
Run it:
java Main
