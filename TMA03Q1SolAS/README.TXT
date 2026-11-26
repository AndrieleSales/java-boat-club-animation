Project "Boat"
Author: Andriele Sales

This project is part of M250 module TMA02 from The Open University.

Date 07/05/2026

This is a very simple project simulating some boats in a cavas. The boat can
be an ordinary boats represented by a hull or a sailing boat represented by 
a hull with a mast.

To use the program, create a boat or sailing boat instance and provide the x
and y coordinates. The size of the canvas is 500x300 so the coordinates must
be within those points to appear in the canvas. Once the object is created, 
invoke makeVisible() method to show the drawing.

The are methods that allows to manipulate the boat on the canvas such as:
    - moveRight()
    - moveLeft()
    - moveUp()
    - moveDown()
    - moveHorizontal(int distance)
    - moveVertical(int distance)
    - slowMoveHorizontal(int distance)
    - slowMoveVertical(int distance)
    - changeSize(int newHeight, int newLength)
    - changeColor(String newColor)
    - erase()


