package com.javachess.core;

import java.util.Objects;
import java.util.Optional;
import java.util.List;

public final class AttackDetector {

    private static final List<Direction> ORTHOGONAL_DIRECTIONS = List.of(
        new Direction(1, 0),
        new Direction(-1, 0),
        new Direction(0, 1),
        new Direction(0, -1)
    );

    public void isSquareAttacked(
        Board board,
        Position square,
        Color byColor
    ){}

    public boolean isAttackedByKnight(
        Board board,
        Position square,
        Color byColor
    ){
        Objects.requireNonNull(board, "Board must not be null");
        Objects.requireNonNull(square, "Square must not be null");
        Objects.requireNonNull(byColor, "Color must not be null");

        int fileSource = square.file();
        int rankSource = square.rank();

        int[] fileVisit = {-2,-1,1,2};
        int[] rankSigns = {-1, 1};

        for(int df : fileVisit){    
            int dr = 3 - Math.abs(df);

            for(int rs : rankSigns){
                int newFile = fileSource + df;
                int newRank = rankSource + rs * dr;

                if(!Position.isInside(newFile, newRank)) continue;

                Position to = new Position(
                    newFile,
                    newRank
                );

                Optional<Piece> dest = board.pieceAt(to);

                if (dest.isEmpty()) {
                    continue;
                }

                Piece piece = dest.get();

                if (piece.type() == PieceType.KNIGHT && piece.color() == byColor)
                    return true;
                
            }
        }
        return false; 
    }

    public boolean isAttackedOrthogonally(
        Board board,
        Position square,
        Color byColor
    ) {
        Objects.requireNonNull(board, "Board must not be null");
        Objects.requireNonNull(square, "Square must not be null");
        Objects.requireNonNull(byColor, "Color must not be null");

        for(Direction d : ORTHOGONAL_DIRECTIONS) {
            int currentFile = square.file();
            int currentRank = square.rank();

            while(true){
                currentFile = currentFile + d.df();
                currentRank = currentRank + d.dr();

                if (!Position.isInside(currentFile, currentRank)) break;
                Position to = new Position(
                    currentFile,
                    currentRank
                );
                
                Optional<Piece> dest = board.pieceAt(to);
                if (dest.isEmpty()) {
                    continue;
                }
                Piece piece = dest.get();
                if (
                    (piece.type() == PieceType.ROOK || piece.type() == PieceType.QUEEN) && 
                    piece.color()== byColor
                )
                    return true;
                
                break;
            }
        }

        return false;
    }
}