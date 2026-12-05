from types import SimpleNamespace

from meridian.queue_engine import category_affinity


def track(**overrides):
    values = {
        "genre": "",
        "bpm": 90.0,
        "energy": 0.42,
        "valence": 0.5,
        "brightness": 0.5,
        "acoustic_flux": 0.3,
        "timbre_flag": "tonal",
        "shape_note": "steady",
    }
    values.update(overrides)
    return SimpleNamespace(**values)


def test_exploration_prefers_moderate_tonal_ambient_music():
    fit = category_affinity(
        track(genre="ambient soundtrack", bpm=82, energy=0.32, brightness=0.38),
        "exploration",
    )
    mismatch = category_affinity(
        track(genre="death metal", bpm=178, energy=0.94, brightness=0.9, timbre_flag="noisy"),
        "exploration",
    )
    assert fit > mismatch


def test_mystery_prefers_dark_low_energy_material():
    fit = category_affinity(
        track(genre="dark ambient", bpm=62, energy=0.2, valence=0.2, brightness=0.18),
        "mystery",
    )
    mismatch = category_affinity(
        track(genre="happy pop", bpm=128, energy=0.8, valence=0.9, brightness=0.9),
        "mystery",
    )
    assert fit > mismatch


def test_social_prefers_warm_mid_tempo_music():
    fit = category_affinity(
        track(genre="jazz folk", bpm=104, energy=0.48, valence=0.72, brightness=0.62),
        "social",
    )
    mismatch = category_affinity(
        track(genre="industrial metal", bpm=174, energy=0.95, valence=0.2, brightness=0.1),
        "social",
    )
    assert fit > mismatch


def test_combat_prefers_high_energy_fast_percussive_music():
    fit = category_affinity(
        track(genre="metal soundtrack", bpm=156, energy=0.88, acoustic_flux=0.72,
              timbre_flag="noisy", shape_note="build"),
        "combat",
    )
    mismatch = category_affinity(
        track(genre="ambient", bpm=58, energy=0.14, acoustic_flux=0.08,
              timbre_flag="tonal", shape_note="steady"),
        "combat",
    )
    assert fit > mismatch


def test_epic_prefers_building_cinematic_music():
    fit = category_affinity(
        track(genre="orchestral soundtrack", bpm=112, energy=0.72, valence=0.62,
              brightness=0.7, shape_note="build"),
        "epic",
    )
    mismatch = category_affinity(
        track(genre="lofi", bpm=65, energy=0.15, valence=0.35,
              brightness=0.15, shape_note="steady"),
        "epic",
    )
    assert fit > mismatch


def test_unknown_category_is_neutral():
    assert category_affinity(track(), None) == 0.5
    assert category_affinity(track(), "not-a-category") == 0.5
