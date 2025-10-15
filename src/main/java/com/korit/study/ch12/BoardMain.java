package com.korit.study.ch12;

public class BoardMain {
    public static void main(String[] args) {
        //Board 배열 - boards -> 게시글 2개

        // Board - id(정수),title(문자열),contents(문자열),writer(Writer)

        //Writer - id(정수), name (문자열)

        //Comment - id(정수), contents(문자열), Writer(writer)
/*
        Writer ww1 = new Writer(1,"글쓴이1");
        Writer ww2 = new Writer(2,"글쓴이2");
        Writer ww3 = new Writer(3,"글쓴이3");
*/
        Writer[] ww = new Writer[3];
        ww[0] = new Writer(1,"글쓴이1");
        ww[1] = new Writer(2,"글쓴이2");
        ww[2] = new Writer(3,"글쓴이3");
        Comment[][] comments = new Comment[2][];
        comments[0] = new Comment[3];
        comments[1] = new Comment[3];


        comments[0][0] =new Comment(1,"내용1",ww[1]);
        comments[0][1]= new Comment(2,"내용2",ww[1]);
        comments[0][2] = new Comment(3,"내용3",ww[1]);

        comments[1][0] =new Comment(1,"내용1_1",ww[1]);
        comments[1][1]= new Comment(2,"내용2_1",ww[1]);
        comments[1][2] = new Comment(3,"내용3_1",ww[1]);

        Board[] boards = new Board[2];
        boards[0] = new Board(1,"야호","랄라",ww[1],comments[0]);
        boards[1] = new Board(1,"집 가고싶다","언제가",ww[2],comments[1]);


        //Board v = new Board(1,"테스트 게시글1","테스트 게시글 내용1",ww[1],x);
        BoardPrintService boardPrintService = new BoardPrintService();
        boardPrintService.printAll(boards);




    }
}
