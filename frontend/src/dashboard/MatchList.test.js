import { render, screen } from "../test-utils";
import MatchList from "./MatchList";

describe('MatchList', () => {
    test('renders correctly', async () => {
        render(<MatchList />)

        const table = screen.getByRole('table', { 'name': /matches/ });
        expect(table).toBeInTheDocument();
    })

    test('renders matches correctly', async () => {
        render(<MatchList />);
        const players1 = await screen.findAllByRole('cell', { 'name': 'player1' });
        expect(players1).toHaveLength(2)

        const editButtons = await screen.findAllByRole('button', { 'name': /join/ });
        expect(editButtons).toHaveLength(2)
    })

})
