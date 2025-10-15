package com.korit.study.ch12;

public class BoardPrintService {
    void printWiter(Writer writer){
        System.out.println("[글쓴이 정보]");
        System.out.println("글쓴이 이름:"+writer.name);

    }
    void printComment(Comment comment){
        System.out.println("[댓글정보]");
        System.out.println("댓글 쓴 사람 :"+comment.writer.name);
        System.out.println("댓글 내용:"+comment.contents);
    }
    void M(){
        System.out.println("[게시판]");
        System.out.println("");

    }
    void printAll(Board[] boards){
        for(Board board: boards){
            System.out.println("게시글 번호:" + board.id );
            System.out.println("게시글 제목:" + board.title );
            System.out.println("게시글 내용:" + board.contents );
            System.out.println("게시글 작성자 id:" + board.writer.id );
            System.out.println("게시글 작성자 이름:" + board.writer.name );
            for(int j = 0; j < board.comments.length; j++) {
                Comment comment = board.comments[j];
                System.out.println("댓글 id:" + comment.id);
                System.out.println("댓글 내용:" + comment.contents);
                System.out.println("댓글 작성자 id" + comment.writer.id);
                System.out.println("댓글 작성자 이름:"+ comment.writer.name);

            }
            System.out.println();
            }
    }


}
