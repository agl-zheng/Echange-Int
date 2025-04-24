def score_affinite_1(hote, visiteur, date_aujourd_hui):
    score = 10  # score initial

    # Calcul des âges en mois
    hote_age_mois = (date_aujourd_hui - hote["naissance"]).days // 30
    visiteur_age_mois = (date_aujourd_hui - visiteur["naissance"]).days // 30

    hote_age_annees = hote_age_mois // 12

    # Différence d'âge en mois
    diff = abs(hote_age_mois - visiteur_age_mois)

    # Calcul du score selon la différence d’âge
    if diff <= 18:
        score += (diff / 12) * (0.9 ** hote_age_annees)
    else:
        score += ((diff / 12) * (0.9 ** hote_age_annees)) * 1.5

    # Penalités genre
    if hote["gender"] != visiteur.get("pair_gender", hote["gender"]):  # ce que le visiteur cherche
        score *= 1.5
    if visiteur["gender"] != hote.get("pair_gender", visiteur["gender"]):  # ce que l’hôte cherche
        score *= 1.5

    # Hobbies en commun
    N = len(set(hote["hobbies"]).intersection(set(visiteur["hobbies"])))
    score *= 0.9 ** N

    return score

