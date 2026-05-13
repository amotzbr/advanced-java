import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;

import java.util.Random;

public class MyProjectController {

    @FXML
    private Canvas canv;
    private GraphicsContext gc;
    Random random = new Random();
    final double LINE_SPACE = 10;
    private double canvasWidth;
    private double canvasHeight;
    private int numVerticalLines;
    private int numHorizontalLines;
    final Double TEN_PERCENT = 0.1;

    public void initialize() {
        gc = canv.getGraphicsContext2D();
        canvasWidth = canv.getWidth();//Canvas width
        canvasHeight = canv.getHeight();//Canvas height
        numVerticalLines = (int) (canvasWidth / LINE_SPACE);//Calculating number of vertical lines
        numHorizontalLines = (int) (canvasHeight / LINE_SPACE);//Calculating number of Horizontal lines
        drawGrid(canvasWidth, canvasHeight, numVerticalLines, numHorizontalLines);//calling drawGrid function
    }

    //    drawGrid function receive  canvas size and number of vertical and horizontal lines
    public void drawGrid(double canvasWidth, double canvasHeight, int numVerticalLines, int numHorizontalLines) {

        gc.clearRect(0, 0, canvasWidth, canvasHeight);//cleaning rectangle

        for (int i = 0; i <= numVerticalLines; i++) {
            double x = i * LINE_SPACE;
            gc.strokeLine(x, 0, x, canvasHeight);//Drawing Vertical Lines
        }
        gc.strokeLine()
        for (int i = 0; i <= numHorizontalLines; i++) {//Drawing Horizontal Lines
            double y = i * LINE_SPACE;
            gc.strokeLine(0, y, canvasWidth, y);
        }
        int totalCells = numVerticalLines * numHorizontalLines;//Number of total cells
        int cellsToFill = (int) (totalCells * TEN_PERCENT);//Cells to fill 10%
        for (int i = 0; i < cellsToFill; i++) {//While there are still cells to fill
            int randomVertical = random.nextInt(numVerticalLines);//Choose random vertical line
            int randomHorizontal = random.nextInt(numHorizontalLines);//Choose random horizontal line
            double x = randomVertical * LINE_SPACE;//Creating x coordinate random vertical*10pxl
            double y = randomHorizontal * LINE_SPACE;//Creating y coordinate random horizontal*10pxl
            gc.fillRect(x, y, LINE_SPACE, LINE_SPACE);//Filling the correct cell using x and y
        }

    }

    //Every press will call the function draw grid again which will create new grid fill with 10% cells
    @FXML
    void btnprs(ActionEvent event) {
        drawGrid(canvasWidth, canvasHeight, numVerticalLines, numHorizontalLines);


    }
}

