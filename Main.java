import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Path2D;
import javax.swing.*;




public class Main {
    public static void main(String[] args) {


        class Vertex
        {
            double[] values = new double[3];




            public Vertex(double x, double y, double z)
            {
                values[0]=x;
                values[1]=y;
                values[2]=z;
            }
        }




        class Triangle
        {
            Vertex v1;
            Vertex v2;
            Vertex v3;




            Triangle(Vertex v1, Vertex v2, Vertex v3)
            {
                this.v1=v1;
                this.v2=v2;
                this.v3=v3;
            }




        }


        class Square
        {
            Vertex v1;
            Vertex v2;
            Vertex v3;
            Vertex v4;


            Square(Vertex v1, Vertex v2, Vertex v3, Vertex v4)
            {
                this.v1=v1;
                this.v2=v2;
                this.v3=v3;
                this.v4 = v4;
            }
        }




        class Matrix
        {
            double[][] values = new double[3][3];
            Matrix(double[][] values)
            {
                this.values = values;
            }




            Vertex transform(Vertex v)
            {
                double[] newValues = new double[3];




                for(int i = 0; i<3;i++)
                {
                    for(int j = 0;j<3;j++)
                    {
                        newValues[i] += v.values[j]*this.values[j][i];
                    }
                }
                return new Vertex(newValues[0],newValues[1],newValues[2] );
            }




            Matrix multiply(Matrix other) {
                Matrix newMatrix = new Matrix(new double[3][3]);
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        for (int k = 0; k < 3; k++) {
                            newMatrix.values[i][j] += other.values[i][k] * this.values[k][j];
                        }
                    }
                }
                return newMatrix;
            }




        }


        JFrame menuFrame = new JFrame("Menu");
        menuFrame.setSize(400,400);


        JLabel label = new JLabel("MatriX");
        JButton cubeButton = new JButton("Cube");
        JButton tetraButton = new JButton("Tetrahedron");
        JButton houseButton = new JButton("House");
        label.setFont(new Font(label.getFont().getName(), Font.PLAIN, 24));


        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BorderLayout());


        menuPanel.add(label, BorderLayout.NORTH);




        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));




        buttonPanel.add(cubeButton);
        buttonPanel.add(tetraButton);
        buttonPanel.add(houseButton);


        menuPanel.add(buttonPanel, BorderLayout.CENTER);








        label.setBounds(20,50,360, 150);


        menuFrame.add(menuPanel);


        menuFrame.setVisible(true);
        menuFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);


        class ClickListener implements ActionListener
        {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frame = new JFrame("Visualizer");
                Container pane = frame.getContentPane();
                pane.setLayout(new BorderLayout());




                JSlider horiSlider = new JSlider(0, 360, 180);
                pane.add(horiSlider, BorderLayout.SOUTH);




                JSlider veriSlider = new JSlider(SwingConstants.VERTICAL, -180, 180, -180);
                pane.add(veriSlider, BorderLayout.EAST);




                JPanel renderPanel = new JPanel() {
                    public void paintComponent(Graphics g)
                    {
                        Graphics2D g2 = (Graphics2D) g;
                        g2.setColor(Color.BLACK);
                        g2.fillRect(0, 0, getWidth(), getHeight());


                        g2.translate(getWidth()/2, getHeight()/2);


                        g2.setColor(Color.BLUE);


                        double veri = Math.toRadians(veriSlider.getValue());
                        double hori = Math.toRadians(horiSlider.getValue());


                        double[][] horiValues = {{Math.cos(hori), 0, -(Math.sin(hori))} ,{0,1,0}, {Math.sin(hori), 0, Math.cos(hori)}};
                        double[][] veriValues = {{1,0,0},{0,Math.cos(veri),Math.sin(veri)}, {0,-(Math.sin(veri)), Math.cos(veri)}};


                        Matrix horiTransform = new Matrix(horiValues);
                        Matrix veriTransform = new Matrix(veriValues);


                        Matrix transform = veriTransform.multiply(horiTransform);


                        if(e.getSource() == cubeButton)
                        {
                            Square[] squares = {new Square(new Vertex(100,100,100), new Vertex(100, -100, 100), new Vertex(-100,-100,100), new Vertex(-100,100,100)),
                                    new Square(new Vertex(100,100,100), new Vertex(100, 100, -100), new Vertex(100,-100,-100), new Vertex(100,-100,100)),
                                    new Square(new Vertex(100,100,-100), new Vertex(-100, 100, -100), new Vertex(-100,-100,-100), new Vertex(100,-100,-100)),
                                    new Square(new Vertex(-100,100,100), new Vertex(-100, -100, 100), new Vertex(-100,-100,-100), new Vertex(-100,100,-100))};
                            for(Square square: squares)
                            {
                                square.v1 = transform.transform(square.v1);
                                square.v2 = transform.transform(square.v2);
                                square.v3 = transform.transform(square.v3);
                                square.v4 = transform.transform(square.v4);




                                Path2D path = new Path2D.Double();
                                path.moveTo(square.v1.values[0], square.v1.values[1]);
                                path.lineTo(square.v2.values[0], square.v2.values[1]);
                                path.lineTo(square.v3.values[0], square.v3.values[1]);
                                path.lineTo(square.v4.values[0], square.v4.values[1]);
                                path.closePath();
                                g2.draw(path);
                            }


                        }
                        else if(e.getSource()== tetraButton)
                        {
                            Triangle[] tris = {new Triangle(new Vertex(100,100,100), new Vertex(-100,-100,100), new Vertex(100,-100,-100)),
                                    new Triangle(new Vertex(100,100,100), new Vertex(-100,-100,100), new Vertex(-100,100,-100)),
                                    new Triangle(new Vertex(-100,100,-100), new Vertex(100,100,100), new Vertex(100,-100,-100)),
                                    new Triangle(new Vertex(-100,100,-100), new Vertex(-100,-100,100), new Vertex(100,-100,-100))};
                            for(Triangle tri: tris)
                            {
                                tri.v1 = transform.transform(tri.v1);
                                tri.v2 = transform.transform(tri.v2);
                                tri.v3 = transform.transform(tri.v3);




                                Path2D path = new Path2D.Double();
                                path.moveTo(tri.v1.values[0], tri.v1.values[1]);
                                path.lineTo(tri.v2.values[0], tri.v2.values[1]);
                                path.lineTo(tri.v3.values[0], tri.v3.values[1]);
                                path.closePath();
                                g2.draw(path);
                            }




                        }
                        else{
                            Square[] houseSquares = {new Square(new Vertex(100,40,100), new Vertex(-100,40,100), new Vertex(-100,-100,100), new Vertex(100,-100,100)),
                                    new Square(new Vertex(100,40,100), new Vertex(100,40,-100), new Vertex(100,-100,-100), new Vertex(100,-100,100)),
                                    new Square(new Vertex(-100,40,-100), new Vertex(-100,40,100), new Vertex(-100,-100,100), new Vertex(-100,-100,-100)),
                                    new Square(new Vertex(100,40,-100), new Vertex(-100,40,-100), new Vertex(-100,-100,-100), new Vertex(100,-100,-100)),
                                    new Square(new Vertex(-20,-100,100), new Vertex(20,-100,100), new Vertex(20,-20,100), new Vertex(-20,-20,100))};




                            Triangle[] houseTriangles = {new Triangle(new Vertex(100,40,100), new Vertex(0,100,0), new Vertex(-100,40,100)),
                                    new Triangle(new Vertex(100,40,100), new Vertex(0,100,0), new Vertex(100,40,-100)),
                                    new Triangle(new Vertex(100,40,-100), new Vertex(0,100,0), new Vertex(-100,40,-100)),
                                    new Triangle(new Vertex(-100,40,100), new Vertex(0,100,0), new Vertex(-100,40,-100))};
                            for(Square square: houseSquares)
                            {
                                square.v1 = transform.transform(square.v1);
                                square.v2 = transform.transform(square.v2);
                                square.v3 = transform.transform(square.v3);
                                square.v4 = transform.transform(square.v4);








                                Path2D path = new Path2D.Double();
                                path.moveTo(square.v1.values[0], square.v1.values[1]);
                                path.lineTo(square.v2.values[0], square.v2.values[1]);
                                path.lineTo(square.v3.values[0], square.v3.values[1]);
                                path.lineTo(square.v4.values[0], square.v4.values[1]);
                                path.closePath();
                                g2.draw(path);




                            }


                            for(Triangle tri: houseTriangles)
                            {
                                tri.v1 = transform.transform(tri.v1);
                                tri.v2 = transform.transform(tri.v2);
                                tri.v3 = transform.transform(tri.v3);


                                Path2D path = new Path2D.Double();
                                path.moveTo(tri.v1.values[0], tri.v1.values[1]);
                                path.lineTo(tri.v2.values[0], tri.v2.values[1]);
                                path.lineTo(tri.v3.values[0], tri.v3.values[1]);
                                path.closePath();
                                g2.draw(path);
                            }


                        }




                    }
                };


                veriSlider.addChangeListener(c -> {
                    renderPanel.repaint();
                });
                horiSlider.addChangeListener(c -> {
                    renderPanel.repaint();
                });


                pane.add(renderPanel, BorderLayout.CENTER);




                frame.setSize(400,400);
                frame.setVisible(true);








            }
        }


        cubeButton.addActionListener(new ClickListener());
        tetraButton.addActionListener(new ClickListener());
        houseButton.addActionListener(new ClickListener());








    }
}

