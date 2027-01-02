package rezero4j.rlearning;

import rezero4j.Agent;
import rezero4j.Environment;

/**
 * 旧 {@code rezero4j.common.Agent} / {@code Gridworld} が前提としていた
 * エージェント基底クラス。欠落していたため最小限で再構成した。
 *
 * <p>状態・行動・報酬などのフィールドと {@code nextState(int)} /
 * {@code reward()} は後継の {@link Agent} から引き継ぐ。旧コードとの
 * 食い違いは次の2点で、ここで吸収する。</p>
 *
 * <ul>
 *   <li>環境への参照名が {@code environment} でなく {@code env} である。
 *       {@link #setEnvironment(Environment)} では両方へ同じ参照を入れるが、
 *       {@code env} へ直接代入した場合は {@code environment} は追随しない。</li>
 *   <li>抽象メソッド {@code reset()} と、戻り値のない {@code getReward()}
 *       を持つ。報酬の取得自体は {@link Agent#reward()} 側で行う。</li>
 * </ul>
 *
 * @author Shin-Ichiro Serizawa <zawashin@outlook.com>
 */
public abstract class RLAgent extends Agent {

    /** 旧コードが使う環境への参照。{@link Agent#environment} と同じ対象を指す。 */
    public Environment env;

    @Override
    public void setEnvironment(Environment environment) {
        super.setEnvironment(environment);
        this.env = environment;
    }

    public abstract void reset();

    public abstract void getReward();
}
