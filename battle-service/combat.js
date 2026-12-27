// The character strikes first, then turns alternate until someone reaches 0 health.
function simulate(character, monster, maxRounds = 100) {
  const hit = Math.max(0, character.attack - monster.defense);
  const counter = Math.max(0, monster.attack - character.defense);
  let characterHp = character.health, monsterHp = monster.health;
  let characterDamage = 0, monsterDamage = 0; // total damage dealt by each side

  for (let round = 0; round < maxRounds && characterHp > 0 && monsterHp > 0; round++) {
    const dealt = Math.min(hit, monsterHp);
    monsterHp -= dealt; characterDamage += dealt;
    if (monsterHp === 0) break;
    const taken = Math.min(counter, characterHp);
    characterHp -= taken; monsterDamage += taken;
  }
  const result = monsterHp === 0 ? 'VICTORY' : characterHp === 0 ? 'DEFEAT' : 'DRAW';
  return { characterDamage, monsterDamage, result };
}
module.exports = simulate;
