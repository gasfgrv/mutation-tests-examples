import math


def bhaskara(a: float, b: float, c: float) -> list[float]:
    delta = b * b - 4 * a * c

    if delta < 0:
        return []

    sqrt = math.sqrt(delta)

    return [
        (-b + sqrt) / (2 * a),
        (-b - sqrt) / (2 * a),
    ]
