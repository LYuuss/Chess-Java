package com.javachess.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

class AttackDetectorTest {

    @Test
    void shouldDetectAttackFromOpponentKnight() {

        Board board = new Board(Map.of(
            Position.fromAlgebraic("f3"), new Piece(Color.BLACK, PieceType.KNIGHT)
        ));
        
        AttackDetector detector = new AttackDetector();

        assertTrue(
            detector.isAttackedByKnight(
                board,
                Position.fromAlgebraic("e1"),
                Color.BLACK 
            )
        );
    }

    @Test
    void shouldNotDetectAttackFromFriendlyKnight() {

        Board board = new Board(Map.of(
            Position.fromAlgebraic("f3"), new Piece(Color.WHITE, PieceType.KNIGHT)
        ));
        
        AttackDetector detector = new AttackDetector();

        assertFalse(
            detector.isAttackedByKnight(
                board,
                Position.fromAlgebraic("e1"),
                Color.BLACK 
            )
        );
    }

    @Test
    void shouldDetectAttackFromOpponentKnightEvenWhenOpponentPieceOccupiedSquare() {

        Board board = new Board(Map.of(
            Position.fromAlgebraic("f3"), new Piece(Color.BLACK, PieceType.KNIGHT),
            Position.fromAlgebraic("e1"), new Piece(Color.BLACK, PieceType.BISHOP)
        ));
        
        AttackDetector detector = new AttackDetector();

        assertTrue(
            detector.isAttackedByKnight(
                board,
                Position.fromAlgebraic("e1"),
                Color.BLACK 
            )
        );
    }

    @Test
    void shouldNotDetectAttackFromOpponentKnightReachability() {

        Board board = new Board(Map.of(
            Position.fromAlgebraic("f3"), new Piece(Color.BLACK, PieceType.KNIGHT)
        ));
        
        AttackDetector detector = new AttackDetector();

        assertFalse(
            detector.isAttackedByKnight(
                board,
                Position.fromAlgebraic("e2"),
                Color.BLACK 
            )
        );
    }

/**
 * 
Test	                                    Configuration	                            Attaque ?
shouldDetectRookAttack	                    Tour noire e8, case e1	                    true
shouldDetectQueenAttackOrthogonally	        Dame noire a1, case a8	                    true
shouldNotDetectRookAttackThroughPiece	    Tour noire e8, pion blanc e4, case e1	    false
shouldDetectAttackOnFriendlyOccupiedSquare	Tour noire e8, fou noir e4, case e4	        true
shouldIgnoreRookOfOtherColor	            Tour blanche e8, case e1, byColor = BLACK	false
shouldNotTreatBishopAsOrthogonalAttacker	Fou noir e8, case e1	                    false
 */
    @Test
    void shouldDetectRookAttack() {
        Board board = new Board(Map.of(
            Position.fromAlgebraic("e8"), new Piece(Color.BLACK, PieceType.ROOK)
        ));
        
        AttackDetector detector = new AttackDetector();

        assertTrue(
            detector.isAttackedOrthogonally(
                board,
                Position.fromAlgebraic("e1"),
                Color.BLACK 
            )
        );
    }

    @Test
    void shouldDetectQueenAttackOrthogonally() {
        Board board = new Board(Map.of(
            Position.fromAlgebraic("a1"), new Piece(Color.BLACK, PieceType.QUEEN)
        ));
        
        AttackDetector detector = new AttackDetector();

        assertTrue(
            detector.isAttackedOrthogonally(
                board,
                Position.fromAlgebraic("a8"),
                Color.BLACK 
            )
        );
    }

    @Test
    void shouldNotDetectRookAttackThroughPiece(){
        Board board = new Board(Map.of(
            Position.fromAlgebraic("e8"), new Piece(Color.BLACK, PieceType.ROOK),
            Position.fromAlgebraic("e4"), new Piece(Color.WHITE, PieceType.PAWN)
        ));
        
        AttackDetector detector = new AttackDetector();

        assertFalse(
            detector.isAttackedOrthogonally(
                board,
                Position.fromAlgebraic("e1"),
                Color.BLACK 
            )
        );
    }

    @Test
    void shouldDetectAttackOnFriendlyOccupiedSquare(){
        Board board = new Board(Map.of(
            Position.fromAlgebraic("e8"), new Piece(Color.BLACK, PieceType.ROOK),
            Position.fromAlgebraic("e4"), new Piece(Color.BLACK, PieceType.BISHOP)
        ));
        
        AttackDetector detector = new AttackDetector();

        assertTrue(
            detector.isAttackedOrthogonally(
                board,
                Position.fromAlgebraic("e4"),
                Color.BLACK 
            )
        );
    }

    @Test
    void shouldIgnoreRookOfOtherColor(){
        Board board = new Board(Map.of(
            Position.fromAlgebraic("e8"), new Piece(Color.WHITE, PieceType.ROOK)
        ));
        
        AttackDetector detector = new AttackDetector();

        assertFalse(
            detector.isAttackedOrthogonally(
                board,
                Position.fromAlgebraic("e1"),
                Color.BLACK 
            )
        );
    }

    @Test
    void shouldNotTreatBishopAsOrthogonalAttacker(){
        Board board = new Board(Map.of(
            Position.fromAlgebraic("e8"), new Piece(Color.BLACK, PieceType.BISHOP)
        ));
        
        AttackDetector detector = new AttackDetector();

        assertFalse(
            detector.isAttackedOrthogonally(
                board,
                Position.fromAlgebraic("e1"),
                Color.BLACK 
            )
        );
    }
}