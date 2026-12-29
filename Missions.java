package unstable.story;

import java.util.List;

/** Liste affichée par l'écran Histoire. num = valeur envoyée à /trigger rg_menu. */
public final class Missions {
    public record Mission(int tab, int num, String title, String info) {}

    public static final List<Mission> ALL = List.of(
        new Mission(4, 997, "Mode FPS", "Moins de chunks actifs autour des bots et pas de promenades. Activé au chargement du monde."),
        new Mission(4, 998, "Réglages normaux", "Remet les réglages habituels de Vexbot."),
        new Mission(1, 995, "Épisode 18 · La ville corrompue", "Parrot : le casse raté, les mines de Reddoons, LuigiToan et l'évasion. D'après le wiki fan."),
        new Mission(0, 101, "Wemmbu 1. L'évasion", "Tu joues Wemmbu. Lieu : Spawn. Adversaires : Bandit_1, Bandit_2, Bandit_3, ClownPierce."),
        new Mission(0, 102, "Wemmbu 2. L'arbre de Mane", "Tu joues Wemmbu. Lieu : La Mafia. Adversaires : ManePear."),
        new Mission(0, 103, "Wemmbu 3. L'otage", "Tu joues Wemmbu. Lieu : La Mafia. Adversaires : FlameFrags."),
        new Mission(0, 104, "Wemmbu 4. La prison", "Tu joues Wemmbu. Lieu : La Mafia. Adversaires : Ashswagg, FlameFrags."),
        new Mission(0, 105, "Wemmbu 5. La colonie", "Tu joues Wemmbu. Lieu : La colonie. Adversaires : FlameFrags, Jaden_MAN."),
        new Mission(0, 106, "Wemmbu 6. Démasqué", "Tu joues Wemmbu. Lieu : Chevalier Invisible. Adversaires : FlameFrags, ParrotX2."),
        new Mission(0, 107, "Wemmbu 7. Libérer Jaden", "Tu joues Wemmbu. Lieu : La Loi. Adversaires : LawSoldier, SargeLAW."),
        new Mission(0, 108, "Wemmbu 8. Le tournoi", "Tu joues Wemmbu. Lieu : Tournoi. Adversaires : FlameFrags."),
        new Mission(0, 109, "Wemmbu 9. Bataille royale", "Tu joues Wemmbu. Lieu : Kings Arc. Adversaires : LawSoldier, LettuceK, SargeLAW."),
        new Mission(0, 110, "Wemmbu 10. NULL", "Tu joues Wemmbu. Lieu : Arc NULL. Adversaires : NullElite, NullSoldier, SpokeIsHere."),
        new Mission(0, 201, "FlameFrags 1. L'évasion", "Tu joues FlameFrags. Lieu : Spawn. Adversaires : Bandit_1, Bandit_2, Bandit_3, ClownPierce."),
        new Mission(0, 202, "FlameFrags 2. Garde de Zam", "Tu joues FlameFrags. Lieu : Empire de Zam. Adversaires : Wemmbu."),
        new Mission(0, 203, "FlameFrags 3. La masse", "Tu joues FlameFrags. Lieu : La Mafia. Adversaires : Wemmbu."),
        new Mission(0, 204, "FlameFrags 4. Les canons", "Tu joues FlameFrags. Lieu : Avant-poste. Adversaires : Wemmbu."),
        new Mission(0, 205, "FlameFrags 5. La piste", "Tu joues FlameFrags. Lieu : La chasse. Adversaires : MinuteTech."),
        new Mission(0, 206, "FlameFrags 6. Le Chevalier", "Tu joues FlameFrags. Lieu : Chevalier Invisible. Adversaires : ParrotX2, Wemmbu."),
        new Mission(0, 207, "FlameFrags 7. Sauver Lomedy", "Tu joues FlameFrags. Lieu : Kings Arc. Adversaires : LawSoldier, SargeLAW."),
        new Mission(0, 208, "FlameFrags 8. Le tournoi", "Tu joues FlameFrags. Lieu : Tournoi. Adversaires : MinuteTech, Wemmbu."),
        new Mission(0, 209, "FlameFrags 9. Les mille", "Tu joues FlameFrags. Lieu : La Loi. Adversaires : LawSoldier, LettuceK, SargeLAW."),
        new Mission(0, 210, "FlameFrags 10. NULL", "Tu joues FlameFrags. Lieu : Arc NULL. Adversaires : NullElite, NullSoldier, SpokeIsHere."),
        new Mission(0, 301, "ParrotX2 1. L'évasion", "Tu joues ParrotX2. Lieu : Spawn. Adversaires : Bandit_1, Bandit_2, Bandit_3, ClownPierce."),
        new Mission(0, 302, "ParrotX2 2. La traque", "Tu joues ParrotX2. Lieu : Chasse. Adversaires : ClownPierce."),
        new Mission(0, 303, "ParrotX2 3. Première Guerre", "Tu joues ParrotX2. Lieu : La Mafia. Adversaires : Ashswagg, Wifies."),
        new Mission(0, 304, "ParrotX2 4. Doomsday", "Tu joues ParrotX2. Lieu : La Mafia. Adversaires : Ashswagg, MafiaRunner."),
        new Mission(0, 305, "ParrotX2 5. La fin", "Tu joues ParrotX2. Lieu : La Mafia. Adversaires : Ashswagg, FlameFrags, MafiaRunner."),
        new Mission(0, 306, "ParrotX2 6. Le traqueur", "Tu joues ParrotX2. Lieu : Chevalier Invisible. Adversaires : Wemmbu."),
        new Mission(0, 307, "ParrotX2 7. District 13", "Tu joues ParrotX2. Lieu : La Loi. Adversaires : LawSoldier, SargeLAW."),
        new Mission(0, 308, "ParrotX2 8. L'élection", "Tu joues ParrotX2. Lieu : Élection. Adversaires : LettuceK, SargeLAW."),
        new Mission(0, 309, "ParrotX2 9. Le premier roi", "Tu joues ParrotX2. Lieu : Élection. Adversaires : LawSoldier, LettuceK."),
        new Mission(0, 310, "ParrotX2 10. NULL", "Tu joues ParrotX2. Lieu : Arc NULL. Adversaires : NullElite, NullSoldier, SpokeIsHere."),
        new Mission(1, 970, "Épisode 21 · Les Far Lands", "Parrot fuit la Mafia et va chercher Horace. Adaptation d’après des résumés de fans."),
        new Mission(1, 980, "Épisode 26 · La Mafia", "Wemmbu : le piège, la dispute pour la masse, Clown. Adaptation d’après des résumés de fans."),
        new Mission(1, 990, "Épisode 27 · La fin de la Mafia", "Spoke détruit les chambres de stase. Adaptation d’après des résumés de fans."),
        new Mission(2, 801, "La base de Flame", "Duel scénarisé. Victoire : mettre les adversaires hors combat."),
        new Mission(2, 802, "La prison de la Mafia", "Duel scénarisé. Victoire : mettre les adversaires hors combat."),
        new Mission(2, 803, "Finale du tournoi", "Duel scénarisé. Victoire : mettre les adversaires hors combat."),
        new Mission(2, 804, "L'avant-poste orbital", "Duel scénarisé. Victoire : mettre les adversaires hors combat."),
        new Mission(2, 805, "La base de Flame II", "Duel scénarisé. Victoire : mettre les adversaires hors combat."),
        new Mission(2, 806, "ShoeBilly contre Wemmbu", "Duel scénarisé. Victoire : mettre les adversaires hors combat."),
        new Mission(2, 807, "La revanche", "Duel scénarisé. Victoire : mettre les adversaires hors combat."),
        new Mission(2, 808, "Au-delà du Nether", "Duel scénarisé. Victoire : mettre les adversaires hors combat."),
        new Mission(2, 809, "TheM0rtis contre Flame", "Duel scénarisé. Victoire : mettre les adversaires hors combat."),
        new Mission(3, 960, "Spawn anarchique", "Exploration libre. Ta progression ne change pas."),
        new Mission(3, 961, "Arbre géant", "Exploration libre. Ta progression ne change pas."),
        new Mission(3, 962, "Manoir de la Mafia", "Exploration libre. Ta progression ne change pas."),
        new Mission(3, 963, "Village fortifié", "Exploration libre. Ta progression ne change pas."),
        new Mission(3, 964, "Petite ville", "Exploration libre. Ta progression ne change pas."),
        new Mission(3, 965, "Tour à l'anneau", "Exploration libre. Ta progression ne change pas."),
        new Mission(3, 966, "Mafia City", "Exploration libre. Ta progression ne change pas."),
        new Mission(3, 967, "Palais doré", "Exploration libre. Ta progression ne change pas."));

    private Missions() {}
}
