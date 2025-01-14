package es.us.dp1.l2_03_24_25.endofline.card;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import es.us.dp1.l2_03_24_25.endofline.card.builder.CardBuilderDirector;
import es.us.dp1.l2_03_24_25.endofline.card.builder.InterfaceCardBuilder;
import es.us.dp1.l2_03_24_25.endofline.exceptions.AccessDeniedException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.InvalidCardException;
import es.us.dp1.l2_03_24_25.endofline.exceptions.InvalidStateException;
import es.us.dp1.l2_03_24_25.endofline.match.Match;
import es.us.dp1.l2_03_24_25.endofline.match.MatchMode;
import es.us.dp1.l2_03_24_25.endofline.state.EnergyType;
import es.us.dp1.l2_03_24_25.endofline.state.State;
import es.us.dp1.l2_03_24_25.endofline.state.StateService;
import es.us.dp1.l2_03_24_25.endofline.user.User;

@ExtendWith(MockitoExtension.class)
public class IsolatedCardServiceTests {

        CardService cs;

        @Mock
        CardRepository cr;

        @Mock
        RawCardRepository rr;

        @Mock
        StateService ss;

        @Mock
        CardBuilderDirector cbd;

        @Mock
        InterfaceCardBuilder cb;

        private Card c1, c2, c3, c4;
        private Match m1, m2, m3;
        private User u1, u2, u3, u4;
        private State s1, s2, s3, s4, s5;
        private RawCard r1, r2, r3, r4, r5, r6, r7, r8, r9;
        private List<Match> matches;
        private List<User> users;
        private List<RawCard> rawCards;
        private List<State> states;

        @BeforeEach
        public void setup() {

                cs = new CardService(cr, rr, ss, cbd);

                users = new ArrayList<>();

                u1 = new User();
                u1.setId(1);
                users.add(u1);
                u2 = new User();
                users.add(u2);
                u2.setId(2);
                u3 = new User();
                users.add(u3);
                u3.setId(3);
                u4 = new User();
                users.add(u4);
                u4.setId(4);

                matches = new ArrayList<>();

                m1 = new Match();
                m1.setId(1);
                m1.setMode(MatchMode.BATTLEROYALE);
                m1.setRound(5);
                m1.setPlayers(new ArrayList<>(List.of(u1, u2, u3)));
                matches.add(m1);

                m2 = new Match();
                m2.setId(2);
                m2.setMode(MatchMode.COOPERATIVE);
                m2.setRound(1);
                m2.setPlayers(new ArrayList<>(List.of(u1, u2, u3, u4)));
                matches.add(m2);

                m3 = new Match();
                m3.setId(3);
                m3.setMode(MatchMode.COOPERATIVE);
                m3.setPlayers(new ArrayList<>(List.of(u1, u2, u3, u4)));
                matches.add(m3);

                c1 = new Card();
                c1.setId(1);
                c1.setMatch(m1);
                c1.setPlayer(u1);
                c1.setPlacedDate(LocalDateTime.now().minusMinutes(20));
                c2 = new Card();
                c2.setId(2);
                c2.setMatch(m1);
                c2.setPlayer(u1);
                c2.setPlacedDate(LocalDateTime.now().minusMinutes(10));
                c3 = new Card();
                c3.setId(3);
                c3.setMatch(m1);
                c3.setPlayer(u1);
                c3.setPlacedDate(LocalDateTime.now().minusMinutes(5));
                c4 = new Card();
                c4.setId(4);
                c4.setMatch(m1);
                c4.setPlayer(u2);
                c4.setPlacedDate(LocalDateTime.now());

                states = new ArrayList<>();

                s1 = new State();
                s1.setMatch(m1);
                s1.setPlayer(u1);
                s1.setStartTime(LocalDateTime.now());
                states.add(s1);

                s2 = new State();
                s2.setMatch(m2);
                s2.setPlayer(u1);
                s2.setHasReloadedHand(true);
                s2.setEnergyType(EnergyType.REVERSE);
                s2.setStartTime(LocalDateTime.now());
                states.add(s2);

                s3 = new State();
                s3.setMatch(m1);
                s3.setPlayer(u2);
                s3.setStartTime(LocalDateTime.now());
                states.add(s3);

                s4 = new State();
                s4.setMatch(m3);
                s4.setPlayer(u1);
                s4.setEnergyType(EnergyType.JUMP_TEAMMATE);
                s4.setStartTime(LocalDateTime.now());
                states.add(s4);

                s5 = new State();
                s5.setMatch(m3);
                s5.setPlayer(u2);
                s5.setStartTime(LocalDateTime.now());
                states.add(s5);

                rawCards = new ArrayList<>();

                r1 = new RawCard();
                r1.setId(1);
                r1.setOutputs(new ArrayList<>(List.of(0, 1, 3)));
                rawCards.add(r1);
                r2 = new RawCard();
                r2.setId(2);
                r2.setOutputs(new ArrayList<>(List.of(0)));
                rawCards.add(r2);
                r3 = new RawCard();
                r3.setId(3);
                r3.setOutputs(new ArrayList<>(List.of(1)));
                rawCards.add(r3);
                r4 = new RawCard();
                r4.setId(4);
                r4.setOutputs(new ArrayList<>(List.of(3)));
                rawCards.add(r4);
                r5 = new RawCard();
                r5.setId(5);
                r5.setOutputs(new ArrayList<>(List.of(0, 1)));
                rawCards.add(r5);
                r6 = new RawCard();
                r6.setId(6);
                r6.setOutputs(new ArrayList<>(List.of(0, 3)));
                rawCards.add(r6);
                r7 = new RawCard();
                r7.setId(7);
                r7.setOutputs(new ArrayList<>(List.of(1, 3)));
                rawCards.add(r7);
                r8 = new RawCard();
                r8.setId(8);
                r8.setOutputs(new ArrayList<>(List.of(0, 1, 3)));
                rawCards.add(r8);
                r9 = new RawCard();
                r9.setId(9);
                r9.setOutputs(new ArrayList<>(List.of(0)));
                rawCards.add(r9);

        }

        @Test
        public void shouldGetLastCardPlaced() {
                when(cr.findAllCardsPlacedOfPlayer(m1.getId(), u1.getId()))
                                .thenReturn(new ArrayList<>(List.of(c1, c2, c3)));
                Card card = cs.getLastCardPlaced(m1, u1, true);
                assertEquals(card, c3);
        }

        @Test
        public void shouldPenultimateCardPlaced() {
                when(cr.findAllCardsPlacedOfPlayer(m1.getId(), u1.getId()))
                                .thenReturn(new ArrayList<>(List.of(c1, c2, c3)));
                Card card = cs.getLastCardPlaced(m1, u1, false);
                assertEquals(card, c2);
        }

        @Test
        public void shouldGetAllPlacedCardsOfMatch() {
                when(cr.findAllCardsPlacedOfMatch(m1.getId())).thenReturn(new ArrayList<>(List.of(c1)));
                List<Card> cards = cs.getAllCards(m1, true);
                assertTrue(cards.contains(c1));
                assertFalse(cards.contains(c2));
        }

        @Test
        public void shouldGetAllNotPlacedCardsOfMatch() {
                when(cr.findAllCardsNotPlacedOfMatch(m1.getId())).thenReturn(new ArrayList<>(List.of(c2, c3)));
                List<Card> cards = cs.getAllCards(m1, false);
                assertFalse(cards.contains(c1));
        }

        @Test
        public void shouldGetAllPlacedCardsOfPlayer() {
                when(cr.findAllCardsPlacedOfPlayer(m1.getId(), u1.getId())).thenReturn(new ArrayList<>(List.of(c1)));
                List<Card> cards = cs.getAllCardsOfPlayer(m1, u1, true);
                assertFalse(cards.contains(c2));
        }

        @Test
        public void shouldGetAllNotPlacedCardsOfPlayer() {
                when(cr.findAllCardsNotPlacedOfPlayer(m1.getId(), u1.getId()))
                                .thenReturn(new ArrayList<>(List.of(c2, c3)));
                List<Card> cards = cs.getAllCardsOfPlayer(m1, u1, false);
                assertFalse(cards.contains(c1));
        }

        @Test
        public void shouldGetAllCardsOfPlayer() {
                when(cr.findByMatchIdAndPlayerId(m1.getId(), u1.getId()))
                                .thenReturn(new ArrayList<>(List.of(c1, c2, c3)));
                List<Card> cards = cs.getAllCardsOfPlayer(m1, u1);
                assertTrue(cards.containsAll(List.of(c1, c2, c3)));
        }

        @Test
        public void shouldSaveCard() {
                when(cr.save(c1)).thenReturn(c1);
                cs.saveCard(c1);
                verify(cr).save(c1);
        }

        @ParameterizedTest
        @ValueSource(ints = { 0, 1, 2, 3, 4 })
        public void shouldChargeHand(int numberOfCardsToCharge) {
                when(cr.findNumberOfCardsNotPlacedOfPlayer(m1.getId(), u1.getId()))
                                .thenReturn((long) numberOfCardsToCharge);

                when(rr.findById(anyInt())).thenReturn(Optional.of(r1));
                when(cbd.getBuilder()).thenReturn(cb);
                when(cb.withMatch(m1)).thenReturn(cb);
                when(cb.withPlayer(u1)).thenReturn(cb);
                when(cb.withRawCard(r1)).thenReturn(cb);

                cs.chargeHand(m1, u1);

                verify(rr, times(5 - numberOfCardsToCharge)).findById(any());
                verify(cr, times(5 - numberOfCardsToCharge)).save(any());
        }

        @Test
        public void shouldCreateInitialHandCard() {
                when(rr.findById(any())).thenReturn(Optional.of(r1));
                when(cbd.getBuilder()).thenReturn(cb);
                when(cb.withMatch(m1)).thenReturn(cb);
                when(cb.withPlayer(u1)).thenReturn(cb);
                when(cb.withPlayer(u2)).thenReturn(cb);
                when(cb.withPlayer(u3)).thenReturn(cb);
                when(cb.withRawCard(r1)).thenReturn(cb);

                cs.initialHandCard(m1);

                verify(cr, times(3)).save(any());
        }

        @Test
        public void shouldCreateNewCard() {
                when(rr.findById(any())).thenReturn(Optional.of(r1));
                when(cbd.getBuilder()).thenReturn(cb);
                when(cb.withMatch(m1)).thenReturn(cb);
                when(cb.withPlayer(u1)).thenReturn(cb);
                when(cb.withRawCard(r1)).thenReturn(cb);

                cs.createNewCard(m1, u1);

                verify(cr, times(1)).save(any());
        }

        @Test
        public void shouldCreateInitialCards() {
                when(rr.findById(r9.getId())).thenReturn(Optional.of(r9));
                when(cbd.getBuilder()).thenReturn(cb);
                when(cb.withMatch(m1)).thenReturn(cb);
                when(cb.withRawCard(r9)).thenReturn(cb);

                cs.initialCards(m1, List.of(u1));

                verify(cr, times(1)).saveAll(any());
        }

        @Test
        public void shouldChangeFirstCards() {
                when(cr.findAllCardsNotPlacedOfPlayer(m2.getId(), u1.getId()))
                                .thenReturn(new ArrayList<>(List.of(c2, c3)));
                when(ss.getTurnOfPlayer(m2, u1)).thenReturn(s1);

                when(rr.findById(anyInt())).thenReturn(Optional.of(r1));
                when(cbd.getBuilder()).thenReturn(cb);
                when(cb.withMatch(m2)).thenReturn(cb);
                when(cb.withPlayer(u1)).thenReturn(cb);
                when(cb.withRawCard(r1)).thenReturn(cb);

                cs.changeFirstCards(m2, u1);

                verify(cr).deleteAll(List.of(c2, c3));
                verify(ss).saveState(s1);
                assertEquals(true, s1.getHasReloadedHand());
        }

        @Test
        public void shouldNotChangeFirstCardsTwice() {
                when(cr.findAllCardsNotPlacedOfPlayer(m2.getId(), u1.getId()))
                                .thenReturn(new ArrayList<>(List.of(c2, c3)));
                when(ss.getTurnOfPlayer(m2, u1)).thenReturn(s2);

                InvalidStateException exception = assertThrows(InvalidStateException.class,
                                () -> cs.changeFirstCards(m2, u1));
                assertEquals(u1.getUsername()
                                + " can only change your first cards once in the first round of " + m2.getName()
                                + " match", exception.getMessage());
        }

        @Test
        public void shouldNotChangeFirstCards() {
                when(cr.findAllCardsNotPlacedOfPlayer(m1.getId(), u1.getId()))
                                .thenReturn(new ArrayList<>(List.of(c2, c3)));
                when(ss.getTurnOfPlayer(m1, u1)).thenReturn(s1);

                InvalidStateException exception = assertThrows(InvalidStateException.class,
                                () -> cs.changeFirstCards(m1, u1));
                assertEquals(u1.getUsername()
                                + " can only change your first cards once in the first round of " + m2.getName()
                                + " match", exception.getMessage());
        }

        @Test
        public void shouldNotValidateTurnBecauseYouPlacedMoreCardsThanAllowed() {
                prepareInvalidTurnTest(u1);
                InvalidCardException exception = assertThrows(InvalidCardException.class,
                                () -> cs.validateTurn(List.of(c1, c2, c3), m1, u1));
                assertEquals(u1.getUsername() + " placed more cards than allowed in " + m1.getName() + " match",
                                exception.getMessage());
        }

        @Test
        public void shouldNotValidateTurnBecauseYouDoNotOwnTheseCards() {
                prepareInvalidTurnTest(u2);
                AccessDeniedException exception = assertThrows(AccessDeniedException.class,
                                () -> cs.validateTurn(List.of(c1, c2, c3), m1, u2));
                assertEquals(u2.getUsername() + "does not own these cards in " + m1.getName() + " match",
                                exception.getMessage());
        }

        private void prepareInvalidTurnTest(User user) {
                when(cr.findAllCardsPlacedOfMatch(m1.getId())).thenReturn(new ArrayList<>(List.of(c1, c2, c3)));
                when(ss.getTurnOfPlayer(m1, user)).thenReturn(s1);
                when(cr.findAllCardsPlacedOfPlayer(m1.getId(), user.getId()))
                                .thenReturn(new ArrayList<>(List.of(c1, c2)));
                when(ss.validateSelectedEnergy(s1, m1.getMaxNumberOfCardsToPlaceByRound())).thenReturn(2);
        }

        @ParameterizedTest
        @CsvFileSource(files = "src/test/resources/testNoValidTurn.csv", numLinesToSkip = 1)
        public void shouldNotValidateTurn(int allPlacedCardsId, int cardsToPlaceId) {
                List<Card> allPlacedCards = readCards("src/test/resources/allPlacedCards.csv", matches, users,
                                rawCards).get(allPlacedCardsId);
                List<Card> cardsToPlace = readCards("src/test/resources/cardsToPlace.csv", matches, users, rawCards)
                                .get(cardsToPlaceId);
                Match match = getMatch(allPlacedCards);
                User user = getUser(cardsToPlace);
                createMatchWithCards(allPlacedCards, cardsToPlace, match, user);
                InvalidCardException exception = assertThrows(InvalidCardException.class,
                                () -> cs.validateTurn(cardsToPlace, match, user));
                assertEquals(user.getUsername() + "'s card could not be placed in " + match.getName() + " match",
                                exception.getMessage());
        }

        @ParameterizedTest
        @CsvFileSource(files = "src/test/resources/testNoValidTurn_lessCards.csv", numLinesToSkip = 1)
        public void shouldNotValidateTurnBecauseYouHaveNotPlacedEnoughCards(int allPlacedCardsId, int cardsToPlaceId) {
                List<Card> allPlacedCards = readCards("src/test/resources/allPlacedCards.csv", matches, users,
                                rawCards).get(allPlacedCardsId);
                List<Card> cardsToPlace = readCards("src/test/resources/cardsToPlace.csv", matches, users, rawCards)
                                .get(cardsToPlaceId);
                Match match = getMatch(allPlacedCards);
                User user = getUser(cardsToPlace);
                createMatchWithCards(allPlacedCards, cardsToPlace, match, user);
                InvalidCardException exception = assertThrows(InvalidCardException.class,
                                () -> cs.validateTurn(cardsToPlace, match, user));
                assertEquals(user.getUsername() + "has not placed enough cards in " + match.getName() + " match",
                                exception.getMessage());
        }

        @ParameterizedTest
        @CsvFileSource(files = "src/test/resources/testValidateTurn.csv", numLinesToSkip = 1)
        public void shouldNotValidateTurnBecauseCardsDoNotExist(int allPlacedCardsId, int cardsToPlaceId,
                        String valid) {
                List<Card> allPlacedCards = readCards("src/test/resources/allPlacedCards.csv", matches, users,
                                rawCards).get(allPlacedCardsId);
                List<Card> cardsToPlace = readCards("src/test/resources/cardsToPlace.csv", matches, users, rawCards)
                                .get(cardsToPlaceId);
                Match match = getMatch(allPlacedCards);
                User user = getUser(cardsToPlace);
                createMatchWithNonExistentCards(allPlacedCards, cardsToPlace, match, user);
                InvalidCardException exception = assertThrows(InvalidCardException.class,
                                () -> cs.validateTurn(cardsToPlace, match, user));
                assertEquals("The card does not exist", exception.getMessage());
        }

        @ParameterizedTest
        @CsvFileSource(files = "src/test/resources/testValidateTurn.csv", numLinesToSkip = 1)
        public void shouldValidateTurn(int allPlacedCardsId, int cardsToPlaceId, String valid) {
                Boolean res = valid.equals("true") ? true : false;
                List<Card> allPlacedCards = readCards("src/test/resources/allPlacedCards.csv", matches, users,
                                rawCards).get(allPlacedCardsId);
                List<Card> cardsToPlace = readCards("src/test/resources/cardsToPlace.csv", matches, users, rawCards)
                                .get(cardsToPlaceId);
                Match match = getMatch(allPlacedCards);
                User user = getUser(cardsToPlace);
                createMatchWithCards(allPlacedCards, cardsToPlace, match, user);
                assertEquals(res, cs.validateTurn(cardsToPlace, match, user));
        }

        @ParameterizedTest
        @CsvFileSource(files = "src/test/resources/testImpossiblePositions.csv", numLinesToSkip = 1)
        public void shouldGetImpossiblePositions(int allPlacedCardsId, int boardSize, int desp, String res) {
                Set<Integer> positions = getPositions(res);
                List<Card> allCardsPlaced = readCards("src/test/resources/allPlacedCards.csv", matches, users,
                                rawCards).get(allPlacedCardsId);
                Card lastPlacedCard = allCardsPlaced.stream()
                                .sorted(Comparator.comparing(Card::getPlacedDate).reversed())
                                .findFirst().get();
                Set<Integer> impossiblePositions = cs.getImpossiblePositions(allCardsPlaced, lastPlacedCard, boardSize,
                                desp);
                assertTrue(impossiblePositions.containsAll(positions));
                assertTrue(positions.containsAll(impossiblePositions));
        }

        @ParameterizedTest
        @CsvFileSource(files = "src/test/resources/testImpossiblePositionsCooperative.csv", numLinesToSkip = 1)
        public void shouldGetImpossiblePositionsCooperative(int allPlacedCardsId, int boardSize, String res) {
                Set<Integer> positions = getPositions(res);
                List<Card> allCardsPlaced = readCards("src/test/resources/allPlacedCards.csv", matches, users,
                                rawCards).get(allPlacedCardsId);
                Card lastPlacedCard = allCardsPlaced.stream()
                                .sorted(Comparator.comparing(Card::getPlacedDate).reversed())
                                .findFirst().get();
                List<Card> allCardsPlacedOfSameColor = allCardsPlaced.stream()
                                .filter(c -> c.getColor().equals(lastPlacedCard.getColor())).toList();
                Set<Integer> impossiblePositionsCooperative = cs.getImpossiblePositionsCooperative(allCardsPlaced,
                                allCardsPlacedOfSameColor, lastPlacedCard, boardSize);
                assertTrue(impossiblePositionsCooperative.containsAll(positions));
                assertTrue(positions.containsAll(impossiblePositionsCooperative));
        }

        private Set<Integer> getPositions(String res) {
                Set<Integer> positions = new HashSet<>();
                for (int i = 0; i < res.length(); i++) {
                        Integer value = Integer.valueOf(String.valueOf(res.charAt(i)));
                        if (value != 5)
                                positions.add(value);
                }
                return positions;
        }

        private Map<Integer, List<Card>> readCards(String csvFile, List<Match> matches, List<User> users,
                        List<RawCard> rawCards) {
                Map<Integer, List<Card>> m = new HashMap<>();
                try {
                        m = Files.lines(Paths.get(csvFile), StandardCharsets.UTF_8).skip(1)
                                        .filter(linea -> !linea.trim().isEmpty())
                                        .map(t -> parseCards(t, matches, users, rawCards))
                                        .collect(Collectors.groupingBy(p -> p.getLeft(),
                                                        Collectors.mapping(Pair::getRight, Collectors.toList())));
                } catch (IOException e) {
                        e.printStackTrace();
                }
                return m;
        }

        private static Pair<Integer, Card> parseCards(String linea, List<Match> matches, List<User> users,
                        List<RawCard> rawCards) {
                if (linea.trim().isEmpty()) {
                        return null;
                }
                String[] info = linea.split(",");
                Integer id = Integer.valueOf(info[0].trim());
                Integer listId = Integer.valueOf(info[1].trim());
                Integer matchId = Integer.valueOf(info[2].trim());
                Match match = matches.stream().filter(m -> m.getId().equals(matchId)).findFirst().get();
                Integer userId = Integer.valueOf(info[3].trim());
                User user = users.stream().filter(u -> u.getId().equals(userId)).findFirst().get();
                Integer x = Integer.valueOf(info[4].trim());
                Integer y = Integer.valueOf(info[5].trim());
                Integer rotation = Integer.valueOf(info[6].trim());
                Integer rawCardId = Integer.valueOf(info[7].trim());
                RawCard rawCard = rawCards.stream().filter(r -> r.getId().equals(rawCardId)).findFirst().get();
                LocalDateTime placedDate = LocalDateTime.parse(info[8].trim(),
                                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                Card card = new Card();
                card.setId(id);
                card.setMatch(match);
                card.setPlayer(user);
                card.setX(x);
                card.setY(y);
                card.setRotation(rotation);
                card.setRawCard(rawCard);
                card.setPlacedDate(placedDate);
                return Pair.of(listId, card);
        }

        private Match getMatch(List<Card> allPlacedCards) {
                Integer matchId = allPlacedCards.stream().map(c -> c.getMatch().getId()).findFirst().get();
                return matches.stream().filter(m -> m.getId().equals(matchId)).findFirst().get();
        }

        private User getUser(List<Card> cardsToPlace) {
                Integer userId = cardsToPlace.stream().map(c -> c.getPlayer().getId()).findFirst().get();
                return users.stream().filter(u -> u.getId().equals(userId)).findFirst().get();
        }

        private State getState(Match match, User user) {
                return states.stream().filter(s -> s.getMatch().getId().equals(match.getId())
                                && s.getPlayer().getId().equals(user.getId())).findFirst().get();
        }

        private void createMatchWithCards(List<Card> allPlacedCards, List<Card> cardsToPlace, Match match, User user) {
                State state = getState(match, user);
                List<Card> allPlacedAllCardsOfPlayer = allPlacedCards.stream()
                                .filter(c -> c.getPlayer().getId().equals(user.getId()))
                                .toList();
                when(cr.findAllCardsPlacedOfMatch(match.getId())).thenReturn(new ArrayList<>(allPlacedCards));
                when(ss.getTurnOfPlayer(match, user)).thenReturn(state);
                when(cr.findAllCardsPlacedOfPlayer(match.getId(), user.getId()))
                                .thenReturn(new ArrayList<>(allPlacedAllCardsOfPlayer));
                when(ss.validateSelectedEnergy(state, match.getMaxNumberOfCardsToPlaceByRound())).thenReturn(2);
                for (Card c : cardsToPlace) {
                        when(cr.findById(c.getId())).thenReturn(Optional.of(c));
                }
        }

        private void createMatchWithNonExistentCards(List<Card> allPlacedCards, List<Card> cardsToPlace, Match match,
                        User user) {
                State state = getState(match, user);
                List<Card> allPlacedAllCardsOfPlayer = allPlacedCards.stream()
                                .filter(c -> c.getPlayer().getId().equals(user.getId()))
                                .toList();
                when(cr.findAllCardsPlacedOfMatch(match.getId())).thenReturn(new ArrayList<>(allPlacedCards));
                when(ss.getTurnOfPlayer(match, user)).thenReturn(state);
                when(cr.findAllCardsPlacedOfPlayer(match.getId(), user.getId()))
                                .thenReturn(new ArrayList<>(allPlacedAllCardsOfPlayer));
                when(ss.validateSelectedEnergy(state, match.getMaxNumberOfCardsToPlaceByRound())).thenReturn(2);
                when(cr.findById(anyInt())).thenReturn(Optional.empty());
        }

}
